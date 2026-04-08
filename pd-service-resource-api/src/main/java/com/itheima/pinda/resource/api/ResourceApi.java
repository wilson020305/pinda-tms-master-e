package com.itheima.pinda.resource.api;

import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.base.R;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.resource.entity.Fleet;
import com.itheima.pinda.resource.entity.Vehicle;
import com.itheima.pinda.resource.entity.Device;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 运输资源管理Feign客户端接口
 */
@FeignClient(name = "pd-resource", path = "/resource")
public interface ResourceApi {

    // ==================== 车队管理 ====================
    
    /**
     * 分页查询车队
     */
    @GetMapping("/fleet/page")
    R<PageResponse<Fleet>> selectFleetPage(@RequestParam("current") Integer current,
                                          @RequestParam("size") Integer size,
                                          @RequestParam(value = "fleetName", required = false) String fleetName,
                                          @RequestParam(value = "fleetCode", required = false) String fleetCode,
                                          @RequestParam(value = "fleetType", required = false) String fleetType,
                                          @RequestParam(value = "status", required = false) String status);

    /**
     * 根据ID查询车队
     */
    @GetMapping("/fleet/{id}")
    R<Fleet> getFleetById(@PathVariable("id") Long id);

    /**
     * 新增车队
     */
    @PostMapping("/fleet")
    R<Boolean> saveFleet(@RequestBody Fleet fleet);

    /**
     * 修改车队
     */
    @PutMapping("/fleet")
    R<Boolean> updateFleet(@RequestBody Fleet fleet);

    /**
     * 删除车队
     */
    @DeleteMapping("/fleet/{id}")
    R<Boolean> deleteFleet(@PathVariable("id") Long id);

    /**
     * 查询所有活跃车队
     */
    @GetMapping("/fleet/active")
    R<List<Fleet>> selectActiveFleets();

    // ==================== 车辆管理 ====================
    
    /**
     * 分页查询车辆
     */
    @GetMapping("/vehicle/page")
    R<PageResponse<Vehicle>> selectVehiclePage(@RequestParam("current") Integer current,
                                              @RequestParam("size") Integer size,
                                              @RequestParam(value = "plateNumber", required = false) String plateNumber,
                                              @RequestParam(value = "vehicleType", required = false) String vehicleType,
                                              @RequestParam(value = "status", required = false) String status,
                                              @RequestParam(value = "fleetId", required = false) Long fleetId);

    /**
     * 根据ID查询车辆
     */
    @GetMapping("/vehicle/{id}")
    R<Vehicle> getVehicleById(@PathVariable("id") Long id);

    /**
     * 新增车辆
     */
    @PostMapping("/vehicle")
    R<Boolean> saveVehicle(@RequestBody Vehicle vehicle);

    /**
     * 修改车辆
     */
    @PutMapping("/vehicle")
    R<Boolean> updateVehicle(@RequestBody Vehicle vehicle);

    /**
     * 删除车辆
     */
    @DeleteMapping("/vehicle/{id}")
    R<Boolean> deleteVehicle(@PathVariable("id") Long id);

    /**
     * 根据车牌号查询车辆
     */
    @GetMapping("/vehicle/plate/{plateNumber}")
    R<Vehicle> getVehicleByPlateNumber(@PathVariable("plateNumber") String plateNumber);

    /**
     * 查询可用车辆
     */
    @GetMapping("/vehicle/available")
    R<List<Vehicle>> selectAvailableVehicles();

    /**
     * 根据车队ID查询车辆
     */
    @GetMapping("/vehicle/fleet/{fleetId}")
    R<List<Vehicle>> selectVehiclesByFleetId(@PathVariable("fleetId") Long fleetId);

    /**
     * 更新车辆状态
     */
    @PutMapping("/vehicle/{id}/status")
    R<Boolean> updateVehicleStatus(@PathVariable("id") Long id, @RequestParam("status") String status);

    /**
     * 分配司机到车辆
     */
    @PutMapping("/vehicle/{vehicleId}/assign-driver")
    R<Boolean> assignDriverToVehicle(@PathVariable("vehicleId") Long vehicleId, 
                                   @RequestParam("driverId") Long driverId);

    /**
     * 分配设备到车辆
     */
    @PutMapping("/vehicle/{vehicleId}/assign-device")
    R<Boolean> assignDeviceToVehicle(@PathVariable("vehicleId") Long vehicleId,
                                   @RequestParam("deviceType") String deviceType,
                                   @RequestParam("deviceId") String deviceId);

    /**
     * 检查车辆是否可用
     */
    @GetMapping("/vehicle/{id}/available")
    R<Boolean> isVehicleAvailable(@PathVariable("id") Long id);

    // ==================== 司机管理 ====================
    
    /**
     * 分页查询司机
     */
    @GetMapping("/driver/page")
    R<PageResponse<Driver>> selectDriverPage(@RequestParam("current") Integer current,
                                            @RequestParam("size") Integer size,
                                            @RequestParam(value = "name", required = false) String name,
                                            @RequestParam(value = "phone", required = false) String phone,
                                            @RequestParam(value = "status", required = false) String status,
                                            @RequestParam(value = "fleetId", required = false) Long fleetId);

    /**
     * 根据ID查询司机
     */
    @GetMapping("/driver/{id}")
    R<Driver> getDriverById(@PathVariable("id") Long id);

    /**
     * 新增司机
     */
    @PostMapping("/driver")
    R<Boolean> saveDriver(@RequestBody Driver driver);

    /**
     * 修改司机
     */
    @PutMapping("/driver")
    R<Boolean> updateDriver(@RequestBody Driver driver);

    /**
     * 删除司机
     */
    @DeleteMapping("/driver/{id}")
    R<Boolean> deleteDriver(@PathVariable("id") Long id);

    /**
     * 根据手机号查询司机
     */
    @GetMapping("/driver/phone/{phone}")
    R<Driver> getDriverByPhone(@PathVariable("phone") String phone);

    /**
     * 根据身份证号查询司机
     */
    @GetMapping("/driver/id-number/{idNumber}")
    R<Driver> getDriverByIdNumber(@PathVariable("idNumber") String idNumber);

    /**
     * 查询在职司机
     */
    @GetMapping("/driver/active")
    R<List<Driver>> selectActiveDrivers();

    /**
     * 根据车队ID查询司机
     */
    @GetMapping("/driver/fleet/{fleetId}")
    R<List<Driver>> selectDriversByFleetId(@PathVariable("fleetId") Long fleetId);

    // ==================== 设备管理 ====================
    
    /**
     * 分页查询设备
     */
    @GetMapping("/device/page")
    R<PageResponse<Device>> selectDevicePage(@RequestParam("current") Integer current,
                                            @RequestParam("size") Integer size,
                                            @RequestParam(value = "deviceCode", required = false) String deviceCode,
                                            @RequestParam(value = "deviceName", required = false) String deviceName,
                                            @RequestParam(value = "deviceType", required = false) String deviceType,
                                            @RequestParam(value = "status", required = false) String status,
                                            @RequestParam(value = "vehicleId", required = false) Long vehicleId);

    /**
     * 根据ID查询设备
     */
    @GetMapping("/device/{id}")
    R<Device> getDeviceById(@PathVariable("id") Long id);

    /**
     * 新增设备
     */
    @PostMapping("/device")
    R<Boolean> saveDevice(@RequestBody Device device);

    /**
     * 修改设备
     */
    @PutMapping("/device")
    R<Boolean> updateDevice(@RequestBody Device device);

    /**
     * 删除设备
     */
    @DeleteMapping("/device/{id}")
    R<Boolean> deleteDevice(@PathVariable("id") Long id);

    /**
     * 根据设备编号查询设备
     */
    @GetMapping("/device/code/{deviceCode}")
    R<Device> getDeviceByDeviceCode(@PathVariable("deviceCode") String deviceCode);

    /**
     * 根据车辆ID查询设备
     */
    @GetMapping("/device/vehicle/{vehicleId}")
    R<List<Device>> selectDevicesByVehicleId(@PathVariable("vehicleId") Long vehicleId);

    /**
     * 根据设备类型查询设备
     */
    @GetMapping("/device/type/{deviceType}")
    R<List<Device>> selectDevicesByType(@PathVariable("deviceType") String deviceType);

    /**
     * 查询正常设备
     */
    @GetMapping("/device/normal")
    R<List<Device>> selectNormalDevices();
}
