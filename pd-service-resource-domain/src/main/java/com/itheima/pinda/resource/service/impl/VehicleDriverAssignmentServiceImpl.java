package com.itheima.pinda.resource.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.resource.entity.VehicleDriverAssignment;
import com.itheima.pinda.resource.mapper.VehicleDriverAssignmentMapper;
import com.itheima.pinda.resource.service.IVehicleDriverAssignmentService;
import com.itheima.pinda.resource.service.IVehicleService;
import com.itheima.pinda.resource.service.IDriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * 车辆司机分配服务实现类
 */
@Service
public class VehicleDriverAssignmentServiceImpl extends ServiceImpl<VehicleDriverAssignmentMapper, VehicleDriverAssignment> 
        implements IVehicleDriverAssignmentService {

    @Autowired
    private IVehicleService vehicleService;

    @Autowired
    private IDriverService driverService;

    @Override
    public IPage<VehicleDriverAssignment> selectAssignmentPage(IPage<VehicleDriverAssignment> page,
                                                              Long vehicleId, Long driverId, 
                                                              String status, Long fleetId) {
        return baseMapper.selectAssignmentPage(page, vehicleId, driverId, status, fleetId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean assignVehicleToDriver(Long vehicleId, Long driverId, LocalDate assignmentDate, String remark) {
        // 验证车辆和司机是否存在
        if (vehicleService.getById(vehicleId) == null) {
            throw new RuntimeException("车辆不存在");
        }
        if (driverService.getById(driverId) == null) {
            throw new RuntimeException("司机不存在");
        }

        // 检查车辆是否已分配
        if (isVehicleAssigned(vehicleId)) {
            throw new RuntimeException("车辆已被分配");
        }

        // 检查司机是否已分配车辆
        if (isDriverAssigned(driverId)) {
            throw new RuntimeException("司机已分配车辆");
        }

        // 创建分配记录
        VehicleDriverAssignment assignment = new VehicleDriverAssignment();
        assignment.setVehicleId(vehicleId);
        assignment.setDriverId(driverId);
        assignment.setAssignmentDate(assignmentDate != null ? assignmentDate : LocalDate.now());
        assignment.setStatus("ACTIVE");
        assignment.setAssignmentType("MANUAL");
        assignment.setPriority("MEDIUM");
        assignment.setIsPrimary(true);
        assignment.setIsTemporary(false);
        assignment.setRemark(remark);

        boolean result = save(assignment);

        if (result) {
            // 更新车辆的当前司机
            vehicleService.updateCurrentDriver(vehicleId, driverId);
            // 更新司机的当前车辆
            driverService.updateCurrentVehicle(driverId, vehicleId);
        }

        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean unassignVehicleFromDriver(Long vehicleId, Long driverId) {
        // 结束当前分配
        int result = baseMapper.endCurrentAssignmentByVehicleId(vehicleId, LocalDate.now(), "手动取消分配", null);
        
        if (result > 0) {
            // 清除车辆的当前司机
            vehicleService.updateCurrentDriver(vehicleId, null);
            // 清除司机的当前车辆
            driverService.updateCurrentVehicle(driverId, null);
            return true;
        }
        
        return false;
    }

    @Override
    public VehicleDriverAssignment getCurrentAssignmentByVehicleId(Long vehicleId) {
        return baseMapper.selectCurrentByVehicleId(vehicleId);
    }

    @Override
    public VehicleDriverAssignment getCurrentAssignmentByDriverId(Long driverId) {
        return baseMapper.selectCurrentByDriverId(driverId);
    }

    @Override
    public List<VehicleDriverAssignment> getAssignmentHistoryByVehicleId(Long vehicleId) {
        return baseMapper.selectHistoryByVehicleId(vehicleId);
    }

    @Override
    public List<VehicleDriverAssignment> getAssignmentHistoryByDriverId(Long driverId) {
        return baseMapper.selectHistoryByDriverId(driverId);
    }

    @Override
    public List<VehicleDriverAssignment> getAssignmentsByFleetId(Long fleetId) {
        return baseMapper.selectByFleetId(fleetId);
    }

    @Override
    public List<VehicleDriverAssignment> getAssignmentsByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    @Override
    public List<VehicleDriverAssignment> getActiveAssignments() {
        return baseMapper.selectActiveAssignments();
    }

    @Override
    public boolean batchUpdateStatus(List<Long> assignmentIds, String status) {
        return baseMapper.batchUpdateStatus(assignmentIds, status) > 0;
    }

    @Override
    public boolean isVehicleAssigned(Long vehicleId) {
        return baseMapper.checkVehicleAssigned(vehicleId) > 0;
    }

    @Override
    public boolean isDriverAssigned(Long driverId) {
        return baseMapper.checkDriverAssigned(driverId) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean transferVehicleAssignment(Long vehicleId, Long fromDriverId, Long toDriverId, 
                                            LocalDate transferDate, String remark) {
        // 验证司机是否存在
        if (driverService.getById(toDriverId) == null) {
            throw new RuntimeException("目标司机不存在");
        }

        // 检查目标司机是否已分配车辆
        if (isDriverAssigned(toDriverId)) {
            throw new RuntimeException("目标司机已分配车辆");
        }

        // 结束原分配
        int endResult = baseMapper.endCurrentAssignmentByVehicleId(vehicleId, transferDate, "转移分配", null);
        
        if (endResult > 0) {
            // 创建新分配
            VehicleDriverAssignment newAssignment = new VehicleDriverAssignment();
            newAssignment.setVehicleId(vehicleId);
            newAssignment.setDriverId(toDriverId);
            newAssignment.setAssignmentDate(transferDate != null ? transferDate : LocalDate.now());
            newAssignment.setStatus("ACTIVE");
            newAssignment.setAssignmentType("TRANSFER");
            newAssignment.setPriority("MEDIUM");
            newAssignment.setAssignmentReason("车辆转移分配");
            newAssignment.setIsPrimary(true);
            newAssignment.setIsTemporary(false);
            newAssignment.setRemark(remark);

            boolean saveResult = save(newAssignment);
            
            if (saveResult) {
                // 更新车辆的当前司机
                vehicleService.updateCurrentDriver(vehicleId, toDriverId);
                // 清除原司机的当前车辆
                driverService.updateCurrentVehicle(fromDriverId, null);
                // 更新新司机的当前车辆
                driverService.updateCurrentVehicle(toDriverId, vehicleId);
                return true;
            }
        }
        
        return false;
    }

    @Override
    public List<VehicleDriverAssignment> getAssignmentStatistics() {
        return baseMapper.selectAssignmentStatistics();
    }

    @Override
    public List<VehicleDriverAssignment> getAssignmentsByDateRange(LocalDate startDate, LocalDate endDate) {
        return baseMapper.selectByDateRange(startDate, endDate);
    }

    @Override
    public boolean validateAssignment(VehicleDriverAssignment assignment) {
        if (assignment == null) {
            return false;
        }

        // 验证必填字段
        if (assignment.getVehicleId() == null) {
            throw new RuntimeException("车辆ID不能为空");
        }

        if (assignment.getDriverId() == null) {
            throw new RuntimeException("司机ID不能为空");
        }

        if (assignment.getAssignmentDate() == null) {
            throw new RuntimeException("分配日期不能为空");
        }

        if (assignment.getStatus() == null || assignment.getStatus().trim().isEmpty()) {
            throw new RuntimeException("分配状态不能为空");
        }

        // 验证状态值
        String[] validStatuses = {"ACTIVE", "INACTIVE", "TRANSFERRED", "ENDED"};
        boolean validStatus = false;
        for (String status : validStatuses) {
            if (status.equals(assignment.getStatus())) {
                validStatus = true;
                break;
            }
        }
        if (!validStatus) {
            throw new RuntimeException("分配状态不正确");
        }

        // 验证分配类型
        if (assignment.getAssignmentType() != null) {
            String[] validTypes = {"MANUAL", "AUTO", "TRANSFER"};
            boolean validType = false;
            for (String type : validTypes) {
                if (type.equals(assignment.getAssignmentType())) {
                    validType = true;
                    break;
                }
            }
            if (!validType) {
                throw new RuntimeException("分配类型不正确");
            }
        }

        // 验证优先级
        if (assignment.getPriority() != null) {
            String[] validPriorities = {"HIGH", "MEDIUM", "LOW"};
            boolean validPriority = false;
            for (String priority : validPriorities) {
                if (priority.equals(assignment.getPriority())) {
                    validPriority = true;
                    break;
                }
            }
            if (!validPriority) {
                throw new RuntimeException("优先级不正确");
            }
        }

        // 验证日期逻辑
        if (assignment.getEndDate() != null && 
            assignment.getEndDate().isBefore(assignment.getAssignmentDate())) {
            throw new RuntimeException("结束日期不能早于分配日期");
        }

        return true;
    }

    @Override
    public boolean createAssignment(VehicleDriverAssignment assignment) {
        // 验证分配信息
        if (!validateAssignment(assignment)) {
            return false;
        }

        // 检查重复分配
        if (baseMapper.checkDuplicateAssignment(assignment.getVehicleId(), assignment.getDriverId(), null) > 0) {
            throw new RuntimeException("该车辆和司机的分配关系已存在");
        }

        // 设置默认值
        if (assignment.getStatus() == null) {
            assignment.setStatus("ACTIVE");
        }
        if (assignment.getAssignmentType() == null) {
            assignment.setAssignmentType("MANUAL");
        }
        if (assignment.getPriority() == null) {
            assignment.setPriority("MEDIUM");
        }
        if (assignment.getIsPrimary() == null) {
            assignment.setIsPrimary(true);
        }
        if (assignment.getIsTemporary() == null) {
            assignment.setIsTemporary(false);
        }

        return save(assignment);
    }

    @Override
    public boolean updateAssignment(VehicleDriverAssignment assignment) {
        // 验证分配信息
        if (!validateAssignment(assignment)) {
            return false;
        }

        // 检查重复分配（排除当前记录）
        if (baseMapper.checkDuplicateAssignment(assignment.getVehicleId(), assignment.getDriverId(), assignment.getId()) > 0) {
            throw new RuntimeException("该车辆和司机的分配关系已存在");
        }

        // 计算实际使用天数
        if (assignment.getEndDate() != null && assignment.getAssignmentDate() != null) {
            long days = ChronoUnit.DAYS.between(assignment.getAssignmentDate(), assignment.getEndDate());
            assignment.setActualDays((int) days);
        }

        return updateById(assignment);
    }

    @Override
    public VehicleDriverAssignment getAssignmentById(Long assignmentId) {
        return getById(assignmentId);
    }

    @Override
    public boolean softDeleteById(Long assignmentId) {
        return baseMapper.softDeleteById(assignmentId) > 0;
    }

    @Override
    public boolean batchSoftDelete(List<Long> assignmentIds) {
        return baseMapper.batchSoftDelete(assignmentIds) > 0;
    }

    @Override
    public boolean endAssignment(Long assignmentId, LocalDate endDate, String remark) {
        return baseMapper.endAssignment(assignmentId, endDate, remark, null) > 0;
    }

    @Override
    public List<VehicleDriverAssignment> getExpiringAssignments(Integer days) {
        return baseMapper.selectExpiringAssignments(days);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean autoAssignVehicle(Long driverId, String vehicleType, Double loadCapacityMin) {
        // 验证司机是否存在
        if (driverService.getById(driverId) == null) {
            throw new RuntimeException("司机不存在");
        }

        // 检查司机是否已分配车辆
        if (isDriverAssigned(driverId)) {
            throw new RuntimeException("司机已分配车辆");
        }

        // 查找可用车辆
        List<VehicleDriverAssignment> availableVehicles = baseMapper.selectAvailableVehicles(vehicleType, loadCapacityMin);
        
        if (availableVehicles.isEmpty()) {
            return false;
        }

        // 选择第一个可用车辆
        Long vehicleId = availableVehicles.get(0).getVehicleId();
        
        // 创建自动分配记录
        VehicleDriverAssignment assignment = new VehicleDriverAssignment();
        assignment.setVehicleId(vehicleId);
        assignment.setDriverId(driverId);
        assignment.setAssignmentDate(LocalDate.now());
        assignment.setStatus("ACTIVE");
        assignment.setAssignmentType("AUTO");
        assignment.setPriority("MEDIUM");
        assignment.setAssignmentReason("系统自动分配");
        assignment.setIsPrimary(true);
        assignment.setIsTemporary(false);

        boolean result = save(assignment);

        if (result) {
            // 更新车辆的当前司机
            vehicleService.updateCurrentDriver(vehicleId, driverId);
            // 更新司机的当前车辆
            driverService.updateCurrentVehicle(driverId, vehicleId);
        }

        return result;
    }

    @Override
    public List<VehicleDriverAssignment> getDriverVehicleUsageStats(Long driverId) {
        return baseMapper.selectDriverVehicleUsageStats(driverId);
    }

    @Override
    public List<VehicleDriverAssignment> getVehicleDriverUsageStats(Long vehicleId) {
        return baseMapper.selectVehicleDriverUsageStats(vehicleId);
    }
}
