package com.itheima.pinda.resource.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.resource.entity.Vehicle;

import java.util.List;

/**
 * 车辆档案服务接口
 */
public interface IVehicleService extends IService<Vehicle> {

    /**
     * 分页查询车辆档案
     *
     * @param page 分页参数
     * @param plateNumber 车牌号
     * @param vehicleType 车辆类型
     * @param status 状态
     * @param fleetId 车队ID
     * @param brandModel 品牌型号
     * @return 车辆分页列表
     */
    IPage<Vehicle> selectVehiclePage(IPage<Vehicle> page, String plateNumber, String vehicleType,
                                   String status, Long fleetId, String brandModel);

    /**
     * 根据机构ID查询车辆
     */
    List<Vehicle> selectByFleetId(Long fleetId);

    /**
     * 根据状态查询车辆
     */
    List<Vehicle> selectByStatus(String status);

    /**
     * 根据车牌号查询车辆
     */
    Vehicle selectByPlateNumber(String plateNumber);

    /**
     * 查询可用车辆
     */
    List<Vehicle> selectAvailableVehicles();

    /**
     * 根据载重范围查询车辆
     */
    List<Vehicle> selectByLoadCapacityRange(Double minLoad, Double maxLoad);

    /**
     * 根据容积范围查询车辆
     */
    List<Vehicle> selectByVolumeRange(Double minVolume, Double maxVolume);

    /**
     * 查询即将到期的保险车辆（现有表结构不支持，返回空列表）
     */
    List<Vehicle> selectInsuranceExpiringVehicles(Integer days);

    /**
     * 查询即将到期的年检车辆（现有表结构不支持，返回空列表）
     */
    List<Vehicle> selectInspectionExpiringVehicles(Integer days);

    /**
     * 更新车辆状态
     */
    boolean updateVehicleStatus(Long vehicleId, String status);

    /**
     * 分配司机到车辆
     */
    boolean assignDriverToVehicle(Long vehicleId, Long driverId);

    /**
     * 分配设备到车辆
     */
    boolean assignDeviceToVehicle(Long vehicleId, String deviceType, String deviceId);

    /**
     * 检查车辆是否可用
     */
    boolean isVehicleAvailable(Long vehicleId);

    /**
     * 根据车辆类型查询车辆
     *
     * @param vehicleType 车辆类型
     * @return 车辆列表
     */
    List<Vehicle> selectByVehicleType(String vehicleType);

    /**
     * 根据车架号查询车辆
     *
     * @param frameNumber 车架号
     * @return 车辆信息
     */
    Vehicle selectByFrameNumber(String frameNumber);

    /**
     * 根据发动机号查询车辆
     *
     * @param engineNumber 发动机号
     * @return 车辆信息
     */
    Vehicle selectByEngineNumber(String engineNumber);

    /**
     * 根据当前司机ID查询车辆
     *
     * @param driverId 司机ID
     * @return 车辆列表
     */
    List<Vehicle> selectByCurrentDriverId(Long driverId);

    /**
     * 查询即将到期的道路运输证车辆
     *
     * @param days 天数
     * @return 车辆列表
     */
    List<Vehicle> selectOperationLicenseExpiringVehicles(Integer days);

    /**
     * 查询需要维护的车辆
     *
     * @return 车辆列表
     */
    List<Vehicle> selectMaintenanceRequiredVehicles();

    /**
     * 根据GPS设备ID查询车辆
     *
     * @param gpsDeviceId GPS设备ID
     * @return 车辆信息
     */
    Vehicle selectByGpsDeviceId(String gpsDeviceId);

    /**
     * 批量更新车辆状态
     *
     * @param vehicleIds 车辆ID列表
     * @param status 状态
     * @return 更新结果
     */
    boolean batchUpdateStatus(List<Long> vehicleIds, String status);

    /**
     * 更新车辆当前司机
     *
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @return 更新结果
     */
    boolean updateCurrentDriver(Long vehicleId, Long driverId);

    /**
     * 更新车辆总里程
     *
     * @param vehicleId 车辆ID
     * @param totalMileage 总里程
     * @return 更新结果
     */
    boolean updateTotalMileage(Long vehicleId, Integer totalMileage);

    /**
     * 软删除车辆
     *
     * @param vehicleId 车辆ID
     * @return 删除结果
     */
    boolean softDeleteById(Long vehicleId);

    /**
     * 批量软删除车辆
     *
     * @param vehicleIds 车辆ID列表
     * @return 删除结果
     */
    boolean batchSoftDelete(List<Long> vehicleIds);

    /**
     * 检查车牌号是否存在
     *
     * @param plateNumber 车牌号
     * @param excludeId 排除的车辆ID
     * @return 是否存在
     */
    boolean checkPlateNumberExists(String plateNumber, Long excludeId);

    /**
     * 检查车架号是否存在
     *
     * @param frameNumber 车架号
     * @param excludeId 排除的车辆ID
     * @return 是否存在
     */
    boolean checkFrameNumberExists(String frameNumber, Long excludeId);

    /**
     * 检查发动机号是否存在
     *
     * @param engineNumber 发动机号
     * @param excludeId 排除的车辆ID
     * @return 是否存在
     */
    boolean checkEngineNumberExists(String engineNumber, Long excludeId);

    /**
     * 查询车辆统计信息
     *
     * @return 车辆统计信息
     */
    List<Vehicle> selectVehicleStatistics();

    /**
     * 创建车辆
     *
     * @param vehicle 车辆信息
     * @return 创建结果
     */
    boolean createVehicle(Vehicle vehicle);

    /**
     * 更新车辆信息
     *
     * @param vehicle 车辆信息
     * @return 更新结果
     */
    boolean updateVehicle(Vehicle vehicle);

    /**
     * 根据ID获取车辆详情
     *
     * @param vehicleId 车辆ID
     * @return 车辆信息
     */
    Vehicle getVehicleById(Long vehicleId);

    /**
     * 验证车辆信息
     *
     * @param vehicle 车辆信息
     * @return 验证结果
     */
    boolean validateVehicle(Vehicle vehicle);

    /**
     * 分配车辆给司机
     *
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @return 分配结果
     */
    boolean assignVehicleToDriver(Long vehicleId, Long driverId);

    /**
     * 取消车辆分配
     *
     * @param vehicleId 车辆ID
     * @return 取消结果
     */
    boolean unassignVehicle(Long vehicleId);
}
