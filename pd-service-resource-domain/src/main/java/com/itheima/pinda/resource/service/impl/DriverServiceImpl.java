package com.itheima.pinda.resource.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.resource.mapper.DriverMapper;
import com.itheima.pinda.resource.service.IDriverService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 司机档案服务实现类
 */
@Service("resourceDriverService")
public class DriverServiceImpl extends ServiceImpl<DriverMapper, Driver> implements IDriverService {

    @Override
    public IPage<Driver> selectDriverPage(IPage<Driver> page, String name, String phone, String driverLicenseType,
                                         String status, Long fleetId) {
        QueryWrapper<Driver> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(name), "name", name)
                .like(StringUtils.hasText(phone), "phone", phone)
                .eq(StringUtils.hasText(driverLicenseType), "driver_license_type", driverLicenseType)
                .eq(StringUtils.hasText(status), "status", status)
                .eq(fleetId != null, "fleet_id", fleetId)
                .eq("is_deleted", 0)
                .orderByDesc("create_time");
        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<Driver> selectByFleetId(Long fleetId) {
        return baseMapper.selectByFleetId(fleetId);
    }

    @Override
    public List<Driver> selectByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    @Override
    public Driver selectByPhone(String phone) {
        return baseMapper.selectByPhone(phone);
    }

    @Override
    public Driver selectByIdNumber(String idNumber) {
        return baseMapper.selectByIdNumber(idNumber);
    }

    @Override
    public List<Driver> selectActiveDrivers() {
        return baseMapper.selectActiveDrivers();
    }

    @Override
    public List<Driver> selectLicenseExpiringDrivers(Integer days) {
        return baseMapper.selectLicenseExpiringDrivers(days);
    }

    @Override
    public List<Driver> selectQualificationExpiringDrivers(Integer days) {
        return baseMapper.selectQualificationExpiringDrivers(days);
    }

    @Override
    public List<Driver> selectByDrivingExperience(Integer minExperience, Integer maxExperience) {
        return baseMapper.selectByDrivingExperience(minExperience, maxExperience);
    }

    @Override
    public boolean updateDriverStatus(Long driverId, String status) {
        Driver driver = getById(driverId);
        if (driver != null) {
            driver.setStatus(status);
            return updateById(driver);
        }
        return false;
    }

    @Override
    public boolean assignVehicleToDriver(Long driverId, Long vehicleId) {
        Driver driver = getById(driverId);
        if (driver != null) {
            driver.setCurrentVehicleId(vehicleId);
            return updateById(driver);
        }
        return false;
    }

    @Override
    public Driver selectByDriverLicenseNumber(String driverLicenseNumber) {
        return baseMapper.selectByDriverLicenseNumber(driverLicenseNumber);
    }

    @Override
    public List<Driver> selectAvailableDrivers() {
        return baseMapper.selectAvailableDrivers();
    }

    @Override
    public List<Driver> selectByDriverLicenseType(String driverLicenseType) {
        return baseMapper.selectByDriverLicenseType(driverLicenseType);
    }

    @Override
    public List<Driver> selectMedicalExamRequiredDrivers() {
        return baseMapper.selectMedicalExamRequiredDrivers();
    }

    @Override
    public Driver selectByCurrentVehicleId(Long vehicleId) {
        return baseMapper.selectByCurrentVehicleId(vehicleId);
    }

    @Override
    public List<Driver> selectBySafetyScoreRange(Double minScore, Double maxScore) {
        return baseMapper.selectBySafetyScoreRange(minScore, maxScore);
    }

    @Override
    public boolean batchUpdateStatus(List<Long> driverIds, String status) {
        return baseMapper.batchUpdateStatus(driverIds, status) > 0;
    }

    @Override
    public boolean updateCurrentVehicle(Long driverId, Long vehicleId) {
        return baseMapper.updateCurrentVehicle(driverId, vehicleId) > 0;
    }

    @Override
    public boolean updateSafetyScore(Long driverId, Double safetyScore) {
        return baseMapper.updateSafetyScore(driverId, safetyScore) > 0;
    }

    @Override
    public boolean updateServiceScore(Long driverId, Double serviceScore) {
        return baseMapper.updateServiceScore(driverId, serviceScore) > 0;
    }

    @Override
    public boolean updateTotalMileage(Long driverId, Integer totalMileage) {
        return baseMapper.updateTotalMileage(driverId, totalMileage) > 0;
    }

    @Override
    public boolean incrementAccidentCount(Long driverId) {
        return baseMapper.incrementAccidentCount(driverId) > 0;
    }

    @Override
    public boolean incrementViolationCount(Long driverId) {
        return baseMapper.incrementViolationCount(driverId) > 0;
    }

    @Override
    public boolean softDeleteById(Long driverId) {
        return baseMapper.softDeleteById(driverId) > 0;
    }

    @Override
    public boolean batchSoftDelete(List<Long> driverIds) {
        return baseMapper.batchSoftDelete(driverIds) > 0;
    }

    @Override
    public boolean checkIdNumberExists(String idNumber, Long excludeId) {
        return baseMapper.checkIdNumberExists(idNumber, excludeId) > 0;
    }

    @Override
    public boolean checkDriverLicenseNumberExists(String driverLicenseNumber, Long excludeId) {
        return baseMapper.checkDriverLicenseNumberExists(driverLicenseNumber, excludeId) > 0;
    }

    @Override
    public boolean checkPhoneExists(String phone, Long excludeId) {
        return baseMapper.checkPhoneExists(phone, excludeId) > 0;
    }

    @Override
    public List<Driver> selectDriverStatistics() {
        return baseMapper.selectDriverStatistics();
    }

    @Override
    public List<Driver> selectByAgeRange(Integer minAge, Integer maxAge) {
        return baseMapper.selectByAgeRange(minAge, maxAge);
    }

    @Override
    public boolean createDriver(Driver driver) {
        // 验证司机信息
        if (!validateDriver(driver)) {
            return false;
        }

        // 检查身份证号是否已存在
        if (checkIdNumberExists(driver.getIdNumber(), null)) {
            throw new RuntimeException("身份证号已存在");
        }

        // 检查驾驶证号是否已存在
        if (checkDriverLicenseNumberExists(driver.getDriverLicenseNumber(), null)) {
            throw new RuntimeException("驾驶证号已存在");
        }

        // 检查手机号是否已存在
        if (checkPhoneExists(driver.getPhone(), null)) {
            throw new RuntimeException("手机号已存在");
        }

        // 设置默认值
        if (driver.getStatus() == null) {
            driver.setStatus("ACTIVE");
        }
        if (driver.getSafetyScore() == null) {
            driver.setSafetyScore(new java.math.BigDecimal("100.0"));
        }
        if (driver.getServiceScore() == null) {
            driver.setServiceScore(new java.math.BigDecimal("100.0"));
        }
        if (driver.getTotalMileage() == null) {
            driver.setTotalMileage(0);
        }
        if (driver.getAccidentCount() == null) {
            driver.setAccidentCount(0);
        }
        if (driver.getViolationCount() == null) {
            driver.setViolationCount(0);
        }

        return save(driver);
    }

    @Override
    public boolean updateDriver(Driver driver) {
        // 验证司机信息
        if (!validateDriver(driver)) {
            return false;
        }

        // 检查身份证号是否已存在（排除当前记录）
        if (checkIdNumberExists(driver.getIdNumber(), driver.getId())) {
            throw new RuntimeException("身份证号已存在");
        }

        // 检查驾驶证号是否已存在（排除当前记录）
        if (checkDriverLicenseNumberExists(driver.getDriverLicenseNumber(), driver.getId())) {
            throw new RuntimeException("驾驶证号已存在");
        }

        // 检查手机号是否已存在（排除当前记录）
        if (checkPhoneExists(driver.getPhone(), driver.getId())) {
            throw new RuntimeException("手机号已存在");
        }

        return updateById(driver);
    }

    @Override
    public Driver getDriverById(Long driverId) {
        return getById(driverId);
    }

    @Override
    public boolean validateDriver(Driver driver) {
        if (driver == null) {
            return false;
        }

        // 验证必填字段
        if (driver.getName() == null || driver.getName().trim().isEmpty()) {
            throw new RuntimeException("司机姓名不能为空");
        }

        if (driver.getIdNumber() == null || driver.getIdNumber().trim().isEmpty()) {
            throw new RuntimeException("身份证号不能为空");
        }

        if (driver.getDriverLicenseNumber() == null || driver.getDriverLicenseNumber().trim().isEmpty()) {
            throw new RuntimeException("驾驶证号不能为空");
        }

        if (driver.getDriverLicenseType() == null || driver.getDriverLicenseType().trim().isEmpty()) {
            throw new RuntimeException("驾驶证类型不能为空");
        }

        if (driver.getPhone() == null || driver.getPhone().trim().isEmpty()) {
            throw new RuntimeException("手机号码不能为空");
        }

        // 验证身份证号格式
        if (!driver.getIdNumber().matches("^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$")) {
            throw new RuntimeException("身份证号格式不正确");
        }

        // 验证手机号格式
        if (!driver.getPhone().matches("^1[3-9]\\d{9}$")) {
            throw new RuntimeException("手机号码格式不正确");
        }

        // 验证驾驶证类型
        String[] validLicenseTypes = {"A1", "A2", "A3", "B1", "B2", "C1", "C2", "C3", "C4"};
        boolean validType = false;
        for (String type : validLicenseTypes) {
            if (type.equals(driver.getDriverLicenseType())) {
                validType = true;
                break;
            }
        }
        if (!validType) {
            throw new RuntimeException("驾驶证类型不正确");
        }

        // 验证状态
        if (driver.getStatus() != null &&
            !"ACTIVE".equals(driver.getStatus()) &&
            !"INACTIVE".equals(driver.getStatus()) &&
            !"SUSPENDED".equals(driver.getStatus())) {
            throw new RuntimeException("司机状态必须是ACTIVE、INACTIVE或SUSPENDED");
        }

        // 验证性别
        if (driver.getGender() != null &&
            !"MALE".equals(driver.getGender()) &&
            !"FEMALE".equals(driver.getGender())) {
            throw new RuntimeException("性别必须是MALE或FEMALE");
        }

        // 验证邮箱格式
        if (driver.getEmail() != null && !driver.getEmail().trim().isEmpty()) {
            if (!driver.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                throw new RuntimeException("邮箱格式不正确");
            }
        }

        // 验证紧急联系人电话格式
        if (driver.getEmergencyPhone() != null && !driver.getEmergencyPhone().trim().isEmpty()) {
            if (!driver.getEmergencyPhone().matches("^1[3-9]\\d{9}$")) {
                throw new RuntimeException("紧急联系人电话格式不正确");
            }
        }

        return true;
    }

    @Override
    public boolean unassignVehicle(Long driverId) {
        return updateCurrentVehicle(driverId, null);
    }
}
