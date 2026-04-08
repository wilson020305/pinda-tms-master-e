package com.itheima.pinda.resource.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.resource.entity.Fleet;
import com.itheima.pinda.resource.mapper.FleetMapper;
import com.itheima.pinda.resource.service.IFleetService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 车队管理服务实现类
 */
@Service
public class FleetServiceImpl extends ServiceImpl<FleetMapper, Fleet> implements IFleetService {

    @Override
    public IPage<Fleet> selectFleetPage(IPage<Fleet> page, String fleetName, String fleetCode, String fleetType,
                                       String status, String managerName, String province, String city) {
        return baseMapper.selectFleetPage(page, fleetName, fleetCode, fleetType, status, managerName, province, city);
    }

    @Override
    public List<Fleet> selectByFleetType(String fleetType) {
        return baseMapper.selectByFleetType(fleetType);
    }

    @Override
    public List<Fleet> selectByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    @Override
    public Fleet selectByFleetCode(String fleetCode) {
        return baseMapper.selectByFleetCode(fleetCode);
    }

    @Override
    public List<Fleet> selectActiveFleets() {
        return baseMapper.selectActiveFleets();
    }

    @Override
    public boolean updateVehicleCount(Long fleetId, Integer vehicleCount) {
        return baseMapper.updateVehicleCount(fleetId, vehicleCount) > 0;
    }

    @Override
    public boolean updateDriverCount(Long fleetId, Integer driverCount) {
        return baseMapper.updateDriverCount(fleetId, driverCount) > 0;
    }

    @Override
    public boolean updateFleetStatus(Long fleetId, String status) {
        Fleet fleet = getById(fleetId);
        if (fleet != null) {
            fleet.setStatus(status);
            return updateById(fleet);
        }
        return false;
    }

    @Override
    public List<Fleet> selectByManagerPhone(String managerPhone) {
        return baseMapper.selectByManagerPhone(managerPhone);
    }

    @Override
    public List<Fleet> selectByLocation(String province, String city, String district) {
        return baseMapper.selectByLocation(province, city, district);
    }

    @Override
    public List<Fleet> selectFleetStatistics() {
        return baseMapper.selectFleetStatistics();
    }

    @Override
    public boolean batchUpdateStatus(List<Long> fleetIds, String status) {
        return baseMapper.batchUpdateStatus(fleetIds, status) > 0;
    }

    @Override
    public List<Fleet> selectAvailableFleets() {
        return baseMapper.selectAvailableFleets();
    }

    @Override
    public Fleet selectByBusinessLicense(String businessLicense) {
        return baseMapper.selectByBusinessLicense(businessLicense);
    }

    @Override
    public Fleet selectFleetDetailById(Long fleetId) {
        return baseMapper.selectFleetDetailById(fleetId);
    }

    @Override
    public boolean softDeleteById(Long fleetId) {
        return baseMapper.softDeleteById(fleetId) > 0;
    }

    @Override
    public boolean batchSoftDelete(List<Long> fleetIds) {
        return baseMapper.batchSoftDelete(fleetIds) > 0;
    }

    @Override
    public boolean checkFleetCodeExists(String fleetCode, Long excludeId) {
        return baseMapper.checkFleetCodeExists(fleetCode, excludeId) > 0;
    }

    @Override
    public boolean checkBusinessLicenseExists(String businessLicense, Long excludeId) {
        return baseMapper.checkBusinessLicenseExists(businessLicense, excludeId) > 0;
    }

    @Override
    public boolean createFleet(Fleet fleet) {
        // 验证车队信息
        if (!validateFleet(fleet)) {
            return false;
        }

        // 检查车队编码是否已存在
        if (checkFleetCodeExists(fleet.getFleetCode(), null)) {
            throw new RuntimeException("车队编码已存在");
        }

        // 检查营业执照号是否已存在
        if (fleet.getBusinessLicense() != null &&
            checkBusinessLicenseExists(fleet.getBusinessLicense(), null)) {
            throw new RuntimeException("营业执照号已存在");
        }

        // 设置默认值
        if (fleet.getVehicleCount() == null) {
            fleet.setVehicleCount(0);
        }
        if (fleet.getDriverCount() == null) {
            fleet.setDriverCount(0);
        }
        if (fleet.getStatus() == null) {
            fleet.setStatus("ACTIVE");
        }

        return save(fleet);
    }

    @Override
    public boolean updateFleet(Fleet fleet) {
        // 验证车队信息
        if (!validateFleet(fleet)) {
            return false;
        }

        // 检查车队编码是否已存在（排除当前记录）
        if (checkFleetCodeExists(fleet.getFleetCode(), fleet.getId())) {
            throw new RuntimeException("车队编码已存在");
        }

        // 检查营业执照号是否已存在（排除当前记录）
        if (fleet.getBusinessLicense() != null &&
            checkBusinessLicenseExists(fleet.getBusinessLicense(), fleet.getId())) {
            throw new RuntimeException("营业执照号已存在");
        }

        return updateById(fleet);
    }

    @Override
    public Fleet getFleetById(Long fleetId) {
        return getById(fleetId);
    }

    @Override
    public boolean validateFleet(Fleet fleet) {
        if (fleet == null) {
            return false;
        }

        // 验证必填字段
        if (fleet.getFleetName() == null || fleet.getFleetName().trim().isEmpty()) {
            throw new RuntimeException("车队名称不能为空");
        }

        if (fleet.getFleetCode() == null || fleet.getFleetCode().trim().isEmpty()) {
            throw new RuntimeException("车队编码不能为空");
        }

        if (fleet.getFleetType() == null || fleet.getFleetType().trim().isEmpty()) {
            throw new RuntimeException("车队类型不能为空");
        }

        // 验证车队类型
        if (!"OWN".equals(fleet.getFleetType()) && !"CONTRACT".equals(fleet.getFleetType())) {
            throw new RuntimeException("车队类型必须是OWN或CONTRACT");
        }

        // 验证状态
        if (fleet.getStatus() != null &&
            !"ACTIVE".equals(fleet.getStatus()) && !"INACTIVE".equals(fleet.getStatus())) {
            throw new RuntimeException("车队状态必须是ACTIVE或INACTIVE");
        }

        // 验证手机号格式
        if (fleet.getManagerPhone() != null && !fleet.getManagerPhone().trim().isEmpty()) {
            if (!fleet.getManagerPhone().matches("^1[3-9]\\d{9}$")) {
                throw new RuntimeException("负责人电话格式不正确");
            }
        }

        // 验证邮箱格式
        if (fleet.getManagerEmail() != null && !fleet.getManagerEmail().trim().isEmpty()) {
            if (!fleet.getManagerEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                throw new RuntimeException("负责人邮箱格式不正确");
            }
        }

        return true;
    }
}
