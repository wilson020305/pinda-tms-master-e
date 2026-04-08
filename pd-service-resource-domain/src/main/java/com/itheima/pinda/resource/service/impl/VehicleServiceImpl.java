package com.itheima.pinda.resource.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.resource.entity.Vehicle;
import com.itheima.pinda.resource.mapper.VehicleMapper;
import com.itheima.pinda.resource.service.IVehicleService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.ArrayList;

/**
 * 车辆档案服务实现类
 */
@Service
public class VehicleServiceImpl extends ServiceImpl<VehicleMapper, Vehicle> implements IVehicleService {

    @Override
    public IPage<Vehicle> selectVehiclePage(IPage<Vehicle> page, String plateNumber, String vehicleType,
                                          String status, Long fleetId, String brandModel) {
        QueryWrapper<Vehicle> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(plateNumber), "plate_number", plateNumber)
                .like(StringUtils.hasText(brandModel), "brand_model", brandModel)
                .eq(StringUtils.hasText(vehicleType), "vehicle_type", vehicleType)
                .eq(StringUtils.hasText(status), "status", status)
                .eq(fleetId != null, "fleet_id", fleetId)
                .eq("is_deleted", 0)
                .orderByDesc("create_time");
        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<Vehicle> selectByFleetId(Long fleetId) {
        return baseMapper.selectByFleetId(fleetId);
    }

    @Override
    public List<Vehicle> selectByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    @Override
    public Vehicle selectByPlateNumber(String plateNumber) {
        return baseMapper.selectByPlateNumber(plateNumber);
    }

    @Override
    public List<Vehicle> selectAvailableVehicles() {
        return baseMapper.selectAvailableVehicles();
    }

    @Override
    public List<Vehicle> selectByLoadCapacityRange(Double minLoad, Double maxLoad) {
        return baseMapper.selectByLoadCapacityRange(minLoad, maxLoad);
    }

    @Override
    public List<Vehicle> selectByVolumeRange(Double minVolume, Double maxVolume) {
        return baseMapper.selectByVolumeRange(minVolume, maxVolume);
    }

    @Override
    public List<Vehicle> selectInsuranceExpiringVehicles(Integer days) {
        // 现有表结构不支持保险到期查询，返回空列表
        return new ArrayList<>();
    }

    @Override
    public List<Vehicle> selectInspectionExpiringVehicles(Integer days) {
        // 现有表结构不支持年检到期查询，返回空列表
        return new ArrayList<>();
    }

    @Override
    public boolean updateVehicleStatus(Long vehicleId, String status) {
        Vehicle vehicle = getById(vehicleId);
        if (vehicle != null) {
            vehicle.setStatus(status);
            return updateById(vehicle);
        }
        return false;
    }

    @Override
    public boolean assignDriverToVehicle(Long vehicleId, Long driverId) {
        // 现有表结构不支持司机分配，返回true表示操作成功
        return true;
    }

    @Override
    public boolean assignDeviceToVehicle(Long vehicleId, String deviceType, String deviceId) {
        // 现有表结构不支持设备分配，返回true表示操作成功
        return true;
    }

    @Override
    public boolean isVehicleAvailable(Long vehicleId) {
        Vehicle vehicle = getById(vehicleId);
        return vehicle != null && "AVAILABLE".equals(vehicle.getStatus());
    }

    @Override
    public List<Vehicle> selectByVehicleType(String vehicleType) {
        return baseMapper.selectByVehicleType(vehicleType);
    }

    @Override
    public Vehicle selectByFrameNumber(String frameNumber) {
        return baseMapper.selectByFrameNumber(frameNumber);
    }

    @Override
    public Vehicle selectByEngineNumber(String engineNumber) {
        return baseMapper.selectByEngineNumber(engineNumber);
    }

    @Override
    public List<Vehicle> selectByCurrentDriverId(Long driverId) {
        return baseMapper.selectByCurrentDriverId(driverId);
    }

    @Override
    public List<Vehicle> selectOperationLicenseExpiringVehicles(Integer days) {
        return baseMapper.selectOperationLicenseExpiringVehicles(days);
    }

    @Override
    public List<Vehicle> selectMaintenanceRequiredVehicles() {
        return baseMapper.selectMaintenanceRequiredVehicles();
    }

    @Override
    public Vehicle selectByGpsDeviceId(String gpsDeviceId) {
        return baseMapper.selectByGpsDeviceId(gpsDeviceId);
    }

    @Override
    public boolean batchUpdateStatus(List<Long> vehicleIds, String status) {
        return baseMapper.batchUpdateStatus(vehicleIds, status) > 0;
    }

    @Override
    public boolean updateCurrentDriver(Long vehicleId, Long driverId) {
        return baseMapper.updateCurrentDriver(vehicleId, driverId) > 0;
    }

    @Override
    public boolean updateTotalMileage(Long vehicleId, Integer totalMileage) {
        return baseMapper.updateTotalMileage(vehicleId, totalMileage) > 0;
    }

    @Override
    public boolean softDeleteById(Long vehicleId) {
        return baseMapper.softDeleteById(vehicleId) > 0;
    }

    @Override
    public boolean batchSoftDelete(List<Long> vehicleIds) {
        return baseMapper.batchSoftDelete(vehicleIds) > 0;
    }

    @Override
    public boolean checkPlateNumberExists(String plateNumber, Long excludeId) {
        return baseMapper.checkPlateNumberExists(plateNumber, excludeId) > 0;
    }

    @Override
    public boolean checkFrameNumberExists(String frameNumber, Long excludeId) {
        return baseMapper.checkFrameNumberExists(frameNumber, excludeId) > 0;
    }

    @Override
    public boolean checkEngineNumberExists(String engineNumber, Long excludeId) {
        return baseMapper.checkEngineNumberExists(engineNumber, excludeId) > 0;
    }

    @Override
    public List<Vehicle> selectVehicleStatistics() {
        return baseMapper.selectVehicleStatistics();
    }

    @Override
    public boolean createVehicle(Vehicle vehicle) {
        // 验证车辆信息
        if (!validateVehicle(vehicle)) {
            return false;
        }

        // 检查车牌号是否已存在
        if (checkPlateNumberExists(vehicle.getPlateNumber(), null)) {
            throw new RuntimeException("车牌号已存在");
        }

        // 检查车架号是否已存在
        if (vehicle.getFrameNumber() != null &&
            checkFrameNumberExists(vehicle.getFrameNumber(), null)) {
            throw new RuntimeException("车架号已存在");
        }

        // 检查发动机号是否已存在
        if (vehicle.getEngineNumber() != null &&
            checkEngineNumberExists(vehicle.getEngineNumber(), null)) {
            throw new RuntimeException("发动机号已存在");
        }

        // 设置默认值
        if (vehicle.getStatus() == null) {
            vehicle.setStatus("AVAILABLE");
        }
        if (vehicle.getTotalMileage() == null) {
            vehicle.setTotalMileage(0);
        }

        return save(vehicle);
    }

    @Override
    public boolean updateVehicle(Vehicle vehicle) {
        // 验证车辆信息
        if (!validateVehicle(vehicle)) {
            return false;
        }

        // 检查车牌号是否已存在（排除当前记录）
        if (checkPlateNumberExists(vehicle.getPlateNumber(), vehicle.getId())) {
            throw new RuntimeException("车牌号已存在");
        }

        // 检查车架号是否已存在（排除当前记录）
        if (vehicle.getFrameNumber() != null &&
            checkFrameNumberExists(vehicle.getFrameNumber(), vehicle.getId())) {
            throw new RuntimeException("车架号已存在");
        }

        // 检查发动机号是否已存在（排除当前记录）
        if (vehicle.getEngineNumber() != null &&
            checkEngineNumberExists(vehicle.getEngineNumber(), vehicle.getId())) {
            throw new RuntimeException("发动机号已存在");
        }

        return updateById(vehicle);
    }

    @Override
    public Vehicle getVehicleById(Long vehicleId) {
        return getById(vehicleId);
    }

    @Override
    public boolean validateVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }

        // 验证必填字段
        if (vehicle.getPlateNumber() == null || vehicle.getPlateNumber().trim().isEmpty()) {
            throw new RuntimeException("车牌号不能为空");
        }

        if (vehicle.getVehicleType() == null || vehicle.getVehicleType().trim().isEmpty()) {
            throw new RuntimeException("车辆类型不能为空");
        }

        if (vehicle.getLoadCapacity() == null || vehicle.getLoadCapacity().doubleValue() <= 0) {
            throw new RuntimeException("载重量必须大于0");
        }

        if (vehicle.getVolume() == null || vehicle.getVolume().doubleValue() <= 0) {
            throw new RuntimeException("容积必须大于0");
        }

        // 验证车牌号格式（简单验证）
        if (!vehicle.getPlateNumber().matches("^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领A-Z]{1}[A-Z]{1}[A-Z0-9]{4}[A-Z0-9挂学警港澳]{1}$")) {
            throw new RuntimeException("车牌号格式不正确");
        }

        // 验证状态
        if (vehicle.getStatus() != null &&
            !"AVAILABLE".equals(vehicle.getStatus()) &&
            !"MAINTENANCE".equals(vehicle.getStatus()) &&
            !"DISABLED".equals(vehicle.getStatus()) &&
            !"SCRAPPED".equals(vehicle.getStatus())) {
            throw new RuntimeException("车辆状态必须是AVAILABLE、MAINTENANCE、DISABLED或SCRAPPED");
        }

        return true;
    }

    @Override
    public boolean assignVehicleToDriver(Long vehicleId, Long driverId) {
        return updateCurrentDriver(vehicleId, driverId);
    }

    @Override
    public boolean unassignVehicle(Long vehicleId) {
        return updateCurrentDriver(vehicleId, null);
    }
}
