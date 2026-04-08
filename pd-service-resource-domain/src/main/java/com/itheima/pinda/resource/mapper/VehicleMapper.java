package com.itheima.pinda.resource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.resource.entity.Vehicle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 车辆档案Mapper接口
 */
@Mapper
public interface VehicleMapper extends BaseMapper<Vehicle> {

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
    IPage<Vehicle> selectVehiclePage(IPage<Vehicle> page,
                                   @Param("plateNumber") String plateNumber,
                                   @Param("vehicleType") String vehicleType,
                                   @Param("status") String status,
                                   @Param("fleetId") Long fleetId,
                                   @Param("brandModel") String brandModel);

    /**
     * 根据机构ID查询车辆
     */
    List<Vehicle> selectByFleetId(@Param("fleetId") Long fleetId);

    /**
     * 根据状态查询车辆
     */
    List<Vehicle> selectByStatus(@Param("status") String status);

    /**
     * 根据车辆类型查询车辆
     *
     * @param vehicleType 车辆类型
     * @return 车辆列表
     */
    List<Vehicle> selectByVehicleType(@Param("vehicleType") String vehicleType);

    /**
     * 根据车牌号查询车辆
     */
    Vehicle selectByPlateNumber(@Param("plateNumber") String plateNumber);

    /**
     * 查询可用车辆
     */
    List<Vehicle> selectAvailableVehicles();

    /**
     * 根据载重范围查询车辆
     */
    List<Vehicle> selectByLoadCapacityRange(@Param("minLoad") Double minLoad, @Param("maxLoad") Double maxLoad);

    /**
     * 根据容积范围查询车辆
     */
    List<Vehicle> selectByVolumeRange(@Param("minVolume") Double minVolume, @Param("maxVolume") Double maxVolume);

    /**
     * 查询即将到期的保险车辆
     */
    List<Vehicle> selectInsuranceExpiringVehicles(@Param("days") Integer days);

    /**
     * 查询即将到期的年检车辆
     */
    List<Vehicle> selectInspectionExpiringVehicles(@Param("days") Integer days);

    /**
     * 根据车架号查询车辆
     *
     * @param frameNumber 车架号
     * @return 车辆信息
     */
    Vehicle selectByFrameNumber(@Param("frameNumber") String frameNumber);

    /**
     * 根据发动机号查询车辆
     *
     * @param engineNumber 发动机号
     * @return 车辆信息
     */
    Vehicle selectByEngineNumber(@Param("engineNumber") String engineNumber);

    /**
     * 根据当前司机ID查询车辆
     *
     * @param driverId 司机ID
     * @return 车辆列表
     */
    List<Vehicle> selectByCurrentDriverId(@Param("driverId") Long driverId);

    /**
     * 查询即将到期的道路运输证车辆
     *
     * @param days 天数
     * @return 车辆列表
     */
    List<Vehicle> selectOperationLicenseExpiringVehicles(@Param("days") Integer days);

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
    Vehicle selectByGpsDeviceId(@Param("gpsDeviceId") String gpsDeviceId);

    /**
     * 批量更新车辆状态
     *
     * @param vehicleIds 车辆ID列表
     * @param status 状态
     * @return 更新结果
     */
    int batchUpdateStatus(@Param("vehicleIds") List<Long> vehicleIds, @Param("status") String status);

    /**
     * 更新车辆当前司机
     *
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @return 更新结果
     */
    int updateCurrentDriver(@Param("vehicleId") Long vehicleId, @Param("driverId") Long driverId);

    /**
     * 更新车辆总里程
     *
     * @param vehicleId 车辆ID
     * @param totalMileage 总里程
     * @return 更新结果
     */
    int updateTotalMileage(@Param("vehicleId") Long vehicleId, @Param("totalMileage") Integer totalMileage);

    /**
     * 软删除车辆
     *
     * @param vehicleId 车辆ID
     * @return 删除结果
     */
    int softDeleteById(@Param("vehicleId") Long vehicleId);

    /**
     * 批量软删除车辆
     *
     * @param vehicleIds 车辆ID列表
     * @return 删除结果
     */
    int batchSoftDelete(@Param("vehicleIds") List<Long> vehicleIds);

    /**
     * 检查车牌号是否存在
     *
     * @param plateNumber 车牌号
     * @param excludeId 排除的车辆ID
     * @return 是否存在
     */
    int checkPlateNumberExists(@Param("plateNumber") String plateNumber, @Param("excludeId") Long excludeId);

    /**
     * 检查车架号是否存在
     *
     * @param frameNumber 车架号
     * @param excludeId 排除的车辆ID
     * @return 是否存在
     */
    int checkFrameNumberExists(@Param("frameNumber") String frameNumber, @Param("excludeId") Long excludeId);

    /**
     * 检查发动机号是否存在
     *
     * @param engineNumber 发动机号
     * @param excludeId 排除的车辆ID
     * @return 是否存在
     */
    int checkEngineNumberExists(@Param("engineNumber") String engineNumber, @Param("excludeId") Long excludeId);

    /**
     * 查询车辆统计信息
     *
     * @return 车辆统计信息
     */
    List<Vehicle> selectVehicleStatistics();
}
