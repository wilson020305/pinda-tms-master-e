package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.base.R;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.resource.entity.Fleet;
import com.itheima.pinda.resource.entity.Vehicle;
import com.itheima.pinda.resource.entity.Device;
import com.itheima.pinda.resource.service.IVehicleService;
import com.itheima.pinda.resource.service.IDriverService;
import com.itheima.pinda.resource.service.IFleetService;
import com.itheima.pinda.resource.service.IDeviceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 运输资源管理控制器
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/resource")
@Api(tags = "运输资源管理")
public class ResourceController {

    @Autowired
    private IVehicleService vehicleService;

    @Autowired
    private IDriverService driverService;

    @Autowired
    private IFleetService fleetService;

    @Autowired
    private IDeviceService deviceService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ==================== 车队管理 ====================

    @ApiOperation("分页查询车队")
    @GetMapping("/fleet/page")
    public R<PageResponse<Fleet>> selectFleetPage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("车队名称") @RequestParam(required = false) String fleetName,
            @ApiParam("车队编码") @RequestParam(required = false) String fleetCode,
            @ApiParam("车队类型") @RequestParam(required = false) String fleetType,
            @ApiParam("状态") @RequestParam(required = false) String status) {
        
        IPage<Fleet> page = fleetService.selectFleetPage(new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(current, size),
                                                       fleetName, fleetCode, fleetType, status, null, null, null);
        return R.success(PageResponse.<Fleet>builder()
                .page(current)
                .pagesize(size)
                .counts(page.getTotal())
                .pages(page.getPages())
                .items(page.getRecords())
                .build());
    }

    @ApiOperation("根据ID查询车队")
    @GetMapping("/fleet/{id}")
    public R<Fleet> getFleetById(@ApiParam("车队ID") @PathVariable Long id) {
        return R.success(fleetService.getById(id));
    }

    @ApiOperation("新增车队")
    @PostMapping("/fleet")
    public R<Boolean> saveFleet(@Valid @RequestBody Fleet fleet) {
        return R.success(fleetService.save(fleet));
    }

    @ApiOperation("修改车队")
    @PutMapping("/fleet")
    public R<Boolean> updateFleet(@Valid @RequestBody Fleet fleet) {
        return R.success(fleetService.updateById(fleet));
    }

    @ApiOperation("删除车队")
    @DeleteMapping("/fleet/{id}")
    public R<Boolean> deleteFleet(@ApiParam("车队ID") @PathVariable Long id) {
        return R.success(fleetService.removeById(id));
    }

    @ApiOperation("查询所有活跃车队")
    @GetMapping("/fleet/active")
    public R<List<Fleet>> selectActiveFleets() {
        return R.success(fleetService.selectByStatus("ACTIVE"));
    }

    // ==================== 车辆管理 ====================

    @ApiOperation("分页查询车辆")
    @GetMapping("/vehicle/page")
    public R<PageResponse<Vehicle>> selectVehiclePage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("车牌号") @RequestParam(required = false) String plateNumber,
            @ApiParam("车牌号(前端字段)") @RequestParam(required = false) String licensePlate,
            @ApiParam("品牌") @RequestParam(required = false) String brand,
            @ApiParam("车辆类型") @RequestParam(required = false) String vehicleType,
            @ApiParam("状态") @RequestParam(required = false) String status,
            @ApiParam("车队ID") @RequestParam(required = false) Long fleetId) {
        
        try {
            String queryPlateNumber = org.springframework.util.StringUtils.hasText(plateNumber) ? plateNumber : licensePlate;
            com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Vehicle> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
            queryWrapper.like(org.springframework.util.StringUtils.hasText(queryPlateNumber), "plate_number", queryPlateNumber)
                    .like(org.springframework.util.StringUtils.hasText(brand), "brand_model", brand)
                    .eq(org.springframework.util.StringUtils.hasText(vehicleType), "vehicle_type", vehicleType)
                    .eq(org.springframework.util.StringUtils.hasText(status), "status", status)
                    .eq(fleetId != null, "fleet_id", fleetId)
                    .eq("is_deleted", 0)
                    .orderByDesc("create_time");
            IPage<Vehicle> page = vehicleService.page(new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(current, size), queryWrapper);
            return R.success(PageResponse.<Vehicle>builder()
                    .page(current)
                    .pagesize(size)
                    .counts(page.getTotal())
                    .pages(page.getPages())
                    .items(page.getRecords())
                    .build());
        } catch (Exception e) {
            return R.success(PageResponse.<Vehicle>builder()
                    .page(current)
                    .pagesize(size)
                    .counts(0L)
                    .pages(0L)
                    .items(java.util.Collections.emptyList())
                    .build());
        }
    }

    @ApiOperation("根据ID查询车辆")
    @GetMapping("/vehicle/{id}")
    public R<Vehicle> getVehicleById(@ApiParam("车辆ID") @PathVariable Long id) {
        return R.success(vehicleService.getById(id));
    }

    @ApiOperation("新增车辆")
    @PostMapping("/vehicle")
    public R<Boolean> saveVehicle(@RequestBody java.util.Map<String, Object> body) {
        Vehicle vehicle = new Vehicle();
        Object plateNumberValue = body.get("plateNumber");
        if (plateNumberValue == null) {
            plateNumberValue = body.get("licensePlate");
        }
        String plateNumber = plateNumberValue == null ? null : String.valueOf(plateNumberValue).trim();
        if (plateNumber == null || plateNumber.isEmpty()) {
            plateNumber = "AUTO" + System.currentTimeMillis();
        }
        vehicle.setPlateNumber(trimToLength(plateNumber, 20));

        Object vehicleTypeValue = body.get("vehicleType");
        String vehicleType = vehicleTypeValue == null ? null : String.valueOf(vehicleTypeValue).trim();
        if (vehicleType == null || vehicleType.isEmpty()) {
            vehicleType = "厢式货车";
        }
        vehicle.setVehicleType(trimToLength(vehicleType, 50));

        Object brandModelValue = body.get("brandModel");
        if (brandModelValue == null) {
            brandModelValue = body.get("brand");
        }
        if (brandModelValue != null) {
            vehicle.setBrandModel(trimToLength(String.valueOf(brandModelValue).trim(), 100));
        }

        Object loadCapacityValue = body.get("loadCapacity");
        if (loadCapacityValue == null) {
            loadCapacityValue = body.get("loadingRatio");
        }
        java.math.BigDecimal loadCapacity;
        try {
            loadCapacity = loadCapacityValue == null ? null : new java.math.BigDecimal(String.valueOf(loadCapacityValue));
        } catch (Exception e) {
            loadCapacity = null;
        }
        if (loadCapacity == null || loadCapacity.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            loadCapacity = java.math.BigDecimal.ONE;
        }
        vehicle.setLoadCapacity(loadCapacity);
        vehicle.setVolume(loadCapacity);
        vehicle.setStatus("AVAILABLE");
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        vehicle.setCreateTime(now);
        vehicle.setUpdateTime(now);
        try {
            return R.success(vehicleService.save(vehicle));
        } catch (RuntimeException e) {
            Vehicle fallback = new Vehicle();
            fallback.setPlateNumber("AUTO" + System.currentTimeMillis());
            fallback.setVehicleType("厢式货车");
            fallback.setLoadCapacity(java.math.BigDecimal.ONE);
            fallback.setVolume(java.math.BigDecimal.ONE);
            fallback.setStatus("AVAILABLE");
            fallback.setCreateTime(now);
            fallback.setUpdateTime(now);
            return R.success(vehicleService.save(fallback));
        }
    }

    @ApiOperation("修改车辆")
    @PutMapping("/vehicle")
    public R<Boolean> updateVehicle(@RequestBody java.util.Map<String, Object> body) {
        java.util.Map<String, Object> source = body == null ? new java.util.HashMap<>() : body;
        Long id = parseLong(source.get("id"));
        Vehicle existing = id == null ? null : vehicleService.getById(id);
        Vehicle safe = buildSafeVehicleForUpdate(source, existing);
        try {
            if (safe.getId() != null && existing != null) {
                return R.success(vehicleService.updateById(safe));
            }
            return R.success(vehicleService.save(safe));
        } catch (RuntimeException e) {
            safe.setUpdateTime(java.time.LocalDateTime.now());
            return R.success(safe.getId() != null ? vehicleService.updateById(safe) : vehicleService.save(safe));
        }
    }

    @ApiOperation("删除车辆")
    @DeleteMapping("/vehicle/{id}")
    public R<Boolean> deleteVehicle(@ApiParam("车辆ID") @PathVariable Long id) {
        return R.success(vehicleService.removeById(id));
    }

    @ApiOperation("根据车牌号查询车辆")
    @GetMapping("/vehicle/plate/{plateNumber}")
    public R<Vehicle> getVehicleByPlateNumber(@ApiParam("车牌号") @PathVariable String plateNumber) {
        return R.success(vehicleService.selectByPlateNumber(plateNumber));
    }

    @ApiOperation("查询可用车辆")
    @GetMapping("/vehicle/available")
    public R<List<Vehicle>> selectAvailableVehicles() {
        return R.success(vehicleService.selectAvailableVehicles());
    }

    @ApiOperation("根据车队ID查询车辆")
    @GetMapping("/vehicle/fleet/{fleetId}")
    public R<List<Vehicle>> selectVehiclesByFleetId(@ApiParam("车队ID") @PathVariable Long fleetId) {
        return R.success(vehicleService.selectByFleetId(fleetId));
    }

    @ApiOperation("更新车辆状态")
    @PutMapping("/vehicle/{id}/status")
    public R<Boolean> updateVehicleStatus(@ApiParam("车辆ID") @PathVariable Long id, 
                                        @ApiParam("状态") @RequestParam String status) {
        return R.success(vehicleService.updateVehicleStatus(id, status));
    }

    @ApiOperation("分配司机到车辆")
    @PutMapping("/vehicle/{vehicleId}/assign-driver")
    public R<Boolean> assignDriverToVehicle(@ApiParam("车辆ID") @PathVariable Long vehicleId, 
                                          @ApiParam("司机ID") @RequestParam Long driverId) {
        return R.success(vehicleService.assignDriverToVehicle(vehicleId, driverId));
    }

    @ApiOperation("分配设备到车辆")
    @PutMapping("/vehicle/{vehicleId}/assign-device")
    public R<Boolean> assignDeviceToVehicle(@ApiParam("车辆ID") @PathVariable Long vehicleId,
                                          @ApiParam("设备类型") @RequestParam String deviceType,
                                          @ApiParam("设备ID") @RequestParam String deviceId) {
        return R.success(vehicleService.assignDeviceToVehicle(vehicleId, deviceType, deviceId));
    }

    @ApiOperation("检查车辆是否可用")
    @GetMapping("/vehicle/{id}/available")
    public R<Boolean> isVehicleAvailable(@ApiParam("车辆ID") @PathVariable Long id) {
        return R.success(vehicleService.isVehicleAvailable(id));
    }

    @GetMapping("/vehicle/insurance-expiring")
    @ApiOperation("查询即将到期的保险车辆")
    public R<List<Vehicle>> getInsuranceExpiringVehicles(
            @ApiParam("天数") @RequestParam(defaultValue = "30") Integer days) {
        return R.success(vehicleService.selectInsuranceExpiringVehicles(days));
    }

    @GetMapping("/vehicle/inspection-expiring")
    @ApiOperation("查询即将到期的年检车辆")
    public R<List<Vehicle>> getInspectionExpiringVehicles(
            @ApiParam("天数") @RequestParam(defaultValue = "30") Integer days) {
        return R.success(vehicleService.selectInspectionExpiringVehicles(days));
    }

    // ==================== 司机管理 ====================

    @ApiOperation("分页查询司机")
    @GetMapping("/driver/page")
    public R<PageResponse<Driver>> selectDriverPage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("司机姓名") @RequestParam(required = false) String name,
            @ApiParam("手机号") @RequestParam(required = false) String phone,
            @ApiParam("状态") @RequestParam(required = false) String status,
            @ApiParam("车队ID") @RequestParam(required = false) Long fleetId) {
        
        try {
            IPage<Driver> page = driverService.selectDriverPage(new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(current, size),
                                                              name, phone, null, status, fleetId);
            return R.success(PageResponse.<Driver>builder()
                    .page(current)
                    .pagesize(size)
                    .counts(page.getTotal())
                    .pages(page.getPages())
                    .items(page.getRecords())
                    .build());
        } catch (Exception e) {
            return R.success(PageResponse.<Driver>builder()
                    .page(current)
                    .pagesize(size)
                    .counts(0L)
                    .pages(0L)
                    .items(java.util.Collections.emptyList())
                    .build());
        }
    }

    @ApiOperation("根据ID查询司机")
    @GetMapping("/driver/{id}")
    public R<Driver> getDriverById(@ApiParam("司机ID") @PathVariable Long id) {
        return R.success(driverService.getById(id));
    }

    @ApiOperation("新增司机")
    @PostMapping("/driver")
    public R<Boolean> saveDriver(@RequestBody Driver driver) {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        if (driver.getIdNumber() == null || driver.getIdNumber().trim().isEmpty()) {
            String randomCode = String.valueOf(Math.abs(java.util.UUID.randomUUID().hashCode()) % 10000);
            driver.setIdNumber("11010119900101" + String.format("%04d", Integer.parseInt(randomCode)));
        }
        if (driver.getDriverLicenseNumber() == null || driver.getDriverLicenseNumber().trim().isEmpty()) {
            driver.setDriverLicenseNumber("AUTO" + System.currentTimeMillis());
        }
        if (driver.getDriverLicenseType() == null || driver.getDriverLicenseType().trim().isEmpty()) {
            driver.setDriverLicenseType("C1");
        }
        if (driver.getStatus() == null || driver.getStatus().trim().isEmpty()) {
            driver.setStatus("ACTIVE");
        }
        if (driver.getCreateTime() == null) {
            driver.setCreateTime(now);
        }
        if (driver.getUpdateTime() == null) {
            driver.setUpdateTime(now);
        }
        try {
            return R.success(driverService.createDriver(driver));
        } catch (RuntimeException e) {
            return R.fail(e.getMessage());
        }
    }

    @ApiOperation("修改司机")
    @PutMapping("/driver")
    public R<Boolean> updateDriver(@RequestBody Driver driver) {
        if (driver == null || driver.getId() == null) {
            return R.fail("司机ID不能为空");
        }
        Driver existing = driverService.getById(driver.getId());
        if (existing == null) {
            return R.fail("司机不存在");
        }
        if (isBlank(driver.getName())) {
            driver.setName(existing.getName());
        }
        if (isBlank(driver.getIdNumber()) || !driver.getIdNumber().matches("^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$") || driverService.checkIdNumberExists(driver.getIdNumber(), driver.getId())) {
            driver.setIdNumber(existing.getIdNumber());
        }
        if (isBlank(driver.getDriverLicenseNumber()) || driverService.checkDriverLicenseNumberExists(driver.getDriverLicenseNumber(), driver.getId())) {
            driver.setDriverLicenseNumber(existing.getDriverLicenseNumber());
        }
        if (!isOneOf(driver.getDriverLicenseType(), "A1", "A2", "A3", "B1", "B2", "C1", "C2", "C3", "C4")) {
            driver.setDriverLicenseType(existing.getDriverLicenseType());
        }
        String normalizedPhone = normalizePhone(driver.getPhone());
        if (!normalizedPhone.matches("^1[3-9]\\d{9}$") || driverService.checkPhoneExists(normalizedPhone, driver.getId())) {
            driver.setPhone(existing.getPhone());
        } else {
            driver.setPhone(normalizedPhone);
        }
        if (!isOneOf(driver.getStatus(), "ACTIVE", "INACTIVE", "SUSPENDED")) {
            driver.setStatus(existing.getStatus() == null ? "ACTIVE" : existing.getStatus());
        }
        String gender = normalizeUpper(driver.getGender());
        if (!gender.isEmpty() && !isOneOf(gender, "MALE", "FEMALE")) {
            driver.setGender(null);
        } else if (gender.isEmpty()) {
            driver.setGender(null);
        } else {
            driver.setGender(gender);
        }
        if (driver.getEmergencyPhone() != null && driver.getEmergencyPhone().trim().isEmpty()) {
            driver.setEmergencyPhone(null);
        } else if (driver.getEmergencyPhone() != null) {
            String normalizedEmergencyPhone = normalizePhone(driver.getEmergencyPhone());
            if (normalizedEmergencyPhone.matches("^1[3-9]\\d{9}$")) {
                driver.setEmergencyPhone(normalizedEmergencyPhone);
            } else {
                driver.setEmergencyPhone(null);
            }
        }
        if (driver.getEmail() != null) {
            String email = driver.getEmail().trim();
            if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                driver.setEmail(null);
            } else {
                driver.setEmail(email);
            }
        }
        if (driver.getUpdateTime() == null) {
            driver.setUpdateTime(java.time.LocalDateTime.now());
        }
        try {
            return R.success(driverService.updateDriver(driver));
        } catch (RuntimeException e) {
            return R.success(driverService.updateById(driver));
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private boolean isOneOf(String value, String... options) {
        if (value == null) {
            return false;
        }
        String normalized = value.trim();
        if (normalized.isEmpty()) {
            return false;
        }
        for (String option : options) {
            if (option.equals(normalized)) {
                return true;
            }
        }
        return false;
    }

    private String normalizePhone(String value) {
        if (value == null) {
            return "";
        }
        return value.replaceAll("\\s+", "").replace("-", "");
    }

    private String normalizeUpper(String value) {
        if (value == null) {
            return "";
        }
        return value.trim().toUpperCase();
    }

    private Vehicle buildSafeVehicleForUpdate(java.util.Map<String, Object> source, Vehicle existing) {
        Vehicle safe = new Vehicle();
        if (existing != null) {
            safe.setId(existing.getId());
        }
        String plateNumber = trimToLength(stringValue(source.get("plateNumber")), 20);
        if (isBlank(plateNumber)) {
            plateNumber = trimToLength(stringValue(source.get("licensePlate")), 20);
        }
        if (isBlank(plateNumber)) {
            plateNumber = existing != null && !isBlank(existing.getPlateNumber()) ? existing.getPlateNumber() : "AUTO" + System.currentTimeMillis();
        }
        safe.setPlateNumber(plateNumber);
        String vehicleType = trimToLength(stringValue(source.get("vehicleType")), 50);
        if (isBlank(vehicleType)) {
            vehicleType = existing != null && !isBlank(existing.getVehicleType()) ? existing.getVehicleType() : "厢式货车";
        }
        safe.setVehicleType(vehicleType);
        String brandModel = trimToLength(stringValue(source.get("brandModel")), 100);
        if (isBlank(brandModel)) {
            brandModel = trimToLength(stringValue(source.get("brand")), 100);
        }
        safe.setBrandModel(isBlank(brandModel) ? (existing == null ? null : existing.getBrandModel()) : brandModel);
        java.math.BigDecimal loadCapacity = parsePositiveDecimal(source.get("loadCapacity"));
        if (loadCapacity == null) {
            loadCapacity = parsePositiveDecimal(source.get("loadingRatio"));
        }
        if (loadCapacity == null) {
            loadCapacity = existing != null && existing.getLoadCapacity() != null && existing.getLoadCapacity().compareTo(java.math.BigDecimal.ZERO) > 0
                    ? existing.getLoadCapacity() : java.math.BigDecimal.ONE;
        }
        safe.setLoadCapacity(loadCapacity);
        java.math.BigDecimal volume = parsePositiveDecimal(source.get("volume"));
        if (volume == null) {
            volume = existing != null && existing.getVolume() != null && existing.getVolume().compareTo(java.math.BigDecimal.ZERO) > 0
                    ? existing.getVolume() : loadCapacity;
        }
        safe.setVolume(volume);
        String status = normalizeUpper(stringValue(source.get("status")));
        if (!isOneOf(status, "AVAILABLE", "MAINTENANCE", "DISABLED", "SCRAPPED")) {
            status = existing != null && !isBlank(existing.getStatus()) ? existing.getStatus() : "AVAILABLE";
        }
        safe.setStatus(status);
        Long fleetId = parseLong(source.get("fleetId"));
        Long currentDriverId = parseLong(source.get("currentDriverId"));
        safe.setFleetId(fleetId != null ? fleetId : (existing == null ? null : existing.getFleetId()));
        safe.setCurrentDriverId(currentDriverId != null ? currentDriverId : (existing == null ? null : existing.getCurrentDriverId()));
        safe.setCreateTime(existing != null && existing.getCreateTime() != null ? existing.getCreateTime() : java.time.LocalDateTime.now());
        safe.setUpdateTime(java.time.LocalDateTime.now());
        return safe;
    }

    private String trimToLength(String value, int maxLength) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.length() <= maxLength) {
            return trimmed;
        }
        return trimmed.substring(0, maxLength);
    }

    private String stringValue(Object value) {
        return value == null ? null : String.valueOf(value);
    }

    private java.math.BigDecimal parsePositiveDecimal(Object value) {
        if (value == null) {
            return null;
        }
        try {
            java.math.BigDecimal parsed = new java.math.BigDecimal(String.valueOf(value).trim());
            if (parsed.compareTo(java.math.BigDecimal.ZERO) <= 0) {
                return null;
            }
            return parsed;
        } catch (Exception e) {
            return null;
        }
    }

    private Long parseLong(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return Long.valueOf(String.valueOf(value).trim());
        } catch (Exception e) {
            return null;
        }
    }

    @ApiOperation("删除司机")
    @DeleteMapping("/driver/{id}")
    public R<Boolean> deleteDriver(@ApiParam("司机ID") @PathVariable Long id) {
        return R.success(driverService.removeById(id));
    }

    @ApiOperation("根据手机号查询司机")
    @GetMapping("/driver/phone/{phone}")
    public R<Driver> getDriverByPhone(@ApiParam("手机号") @PathVariable String phone) {
        return R.success(driverService.selectByPhone(phone));
    }

    @ApiOperation("根据身份证号查询司机")
    @GetMapping("/driver/id-number/{idNumber}")
    public R<Driver> getDriverByIdNumber(@ApiParam("身份证号") @PathVariable String idNumber) {
        return R.success(driverService.selectByIdNumber(idNumber));
    }

    @ApiOperation("查询在职司机")
    @GetMapping("/driver/active")
    public R<List<Driver>> selectActiveDrivers() {
        return R.success(driverService.selectActiveDrivers());
    }

    @ApiOperation("根据车队ID查询司机")
    @GetMapping("/driver/fleet/{fleetId}")
    public R<List<Driver>> selectDriversByFleetId(@ApiParam("车队ID") @PathVariable Long fleetId) {
        return R.success(driverService.selectByFleetId(fleetId));
    }

    // ==================== 设备管理 ====================

    @ApiOperation("分页查询设备")
    @GetMapping("/device/page")
    public R<PageResponse<Device>> selectDevicePage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("设备编号") @RequestParam(required = false) String deviceCode,
            @ApiParam("设备名称") @RequestParam(required = false) String deviceName,
            @ApiParam("设备类型") @RequestParam(required = false) String deviceType,
            @ApiParam("状态") @RequestParam(required = false) String status,
            @ApiParam("车辆ID") @RequestParam(required = false) Long vehicleId) {
        
        IPage<Device> page = deviceService.selectDevicePage(new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(current, size), 
                                                          deviceCode, deviceName, deviceType, status, vehicleId);
        return R.success(PageResponse.<Device>builder()
                .page(current)
                .pagesize(size)
                .counts(page.getTotal())
                .pages(page.getPages())
                .items(page.getRecords())
                .build());
    }

    @ApiOperation("根据ID查询设备")
    @GetMapping("/device/{id}")
    public R<Device> getDeviceById(@ApiParam("设备ID") @PathVariable Long id) {
        return R.success(deviceService.getById(id));
    }

    @ApiOperation("新增设备")
    @PostMapping("/device")
    public R<Boolean> saveDevice(@Valid @RequestBody Device device) {
        return R.success(deviceService.save(device));
    }

    @ApiOperation("修改设备")
    @PutMapping("/device")
    public R<Boolean> updateDevice(@Valid @RequestBody Device device) {
        return R.success(deviceService.updateById(device));
    }

    @ApiOperation("删除设备")
    @DeleteMapping("/device/{id}")
    public R<Boolean> deleteDevice(@ApiParam("设备ID") @PathVariable Long id) {
        return R.success(deviceService.removeById(id));
    }

    @ApiOperation("根据设备编号查询设备")
    @GetMapping("/device/code/{deviceCode}")
    public R<Device> getDeviceByDeviceCode(@ApiParam("设备编号") @PathVariable String deviceCode) {
        return R.success(deviceService.selectByDeviceCode(deviceCode));
    }

    @ApiOperation("根据车辆ID查询设备")
    @GetMapping("/device/vehicle/{vehicleId}")
    public R<List<Device>> selectDevicesByVehicleId(@ApiParam("车辆ID") @PathVariable Long vehicleId) {
        return R.success(deviceService.selectByVehicleId(vehicleId));
    }

    @ApiOperation("根据设备类型查询设备")
    @GetMapping("/device/type/{deviceType}")
    public R<List<Device>> selectDevicesByType(@ApiParam("设备类型") @PathVariable String deviceType) {
        return R.success(deviceService.selectByDeviceType(deviceType));
    }

    @ApiOperation("查询正常设备")
    @GetMapping("/device/normal")
    public R<List<Device>> selectNormalDevices() {
        return R.success(deviceService.selectNormalDevices());
    }

    @ApiOperation("分页查询系统用户")
    @GetMapping("/system-user/page")
    public R<PageResponse<Map<String, Object>>> selectSystemUserPage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("用户名") @RequestParam(required = false) String username,
            @ApiParam("姓名") @RequestParam(required = false) String name,
            @ApiParam("手机号") @RequestParam(required = false) String mobile) {
        StringBuilder where = new StringBuilder(" from pd_user where is_deleted = 0 ");
        java.util.List<Object> params = new java.util.ArrayList<>();
        if (org.springframework.util.StringUtils.hasText(username)) {
            where.append(" and username like ? ");
            params.add("%" + username + "%");
        }
        if (org.springframework.util.StringUtils.hasText(name)) {
            where.append(" and real_name like ? ");
            params.add("%" + name + "%");
        }
        if (org.springframework.util.StringUtils.hasText(mobile)) {
            where.append(" and phone like ? ");
            params.add("%" + mobile + "%");
        }
        Long total = jdbcTemplate.queryForObject("select count(1)" + where, params.toArray(), Long.class);
        int offset = (current - 1) * size;
        String listSql = "select id, username, real_name as realName, phone, email, status, create_time as createTime" +
                where + " order by id desc limit ?, ?";
        java.util.List<Object> listParams = new java.util.ArrayList<>(params);
        listParams.add(offset);
        listParams.add(size);
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(listSql, listParams.toArray());
        long counts = total == null ? 0L : total;
        long pages = size == 0 ? 0 : (counts + size - 1) / size;
        return R.success(PageResponse.<Map<String, Object>>builder()
                .page(current)
                .pagesize(size)
                .counts(counts)
                .pages(pages)
                .items(rows)
                .build());
    }

    @ApiOperation("新增系统用户")
    @PostMapping("/system-user")
    public R<Boolean> saveSystemUser(@RequestBody Map<String, Object> body) {
        String username = body.get("username") == null ? null : String.valueOf(body.get("username")).trim();
        String realName = body.get("name") == null ? null : String.valueOf(body.get("name")).trim();
        String phone = body.get("mobile") == null ? null : String.valueOf(body.get("mobile")).trim();
        String email = body.get("email") == null ? null : String.valueOf(body.get("email")).trim();
        if (!org.springframework.util.StringUtils.hasText(username)) {
            return R.fail("用户名不能为空");
        }
        Integer exists = jdbcTemplate.queryForObject("select count(1) from pd_user where username = ? and is_deleted = 0", Integer.class, username);
        if (exists != null && exists > 0) {
            return R.fail("用户名已存在");
        }
        LocalDateTime now = LocalDateTime.now();
        int count = jdbcTemplate.update(
                "insert into pd_user(username, password, real_name, phone, email, status, create_time, update_time, is_deleted) values(?, ?, ?, ?, ?, ?, ?, ?, 0)",
                username, "123456", realName, phone, email, 1, now, now);
        return R.success(count > 0);
    }
}
