package com.itheima.pinda.resource.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.resource.entity.Driver;

import java.util.List;

/**
 * 司机档案服务接口
 */
public interface IDriverService extends IService<Driver> {

    /**
     * 分页查询司机档案
     *
     * @param page 分页参数
     * @param name 司机姓名
     * @param phone 手机号码
     * @param driverLicenseType 驾驶证类型
     * @param status 状态
     * @param fleetId 车队ID
     * @return 司机分页列表
     */
    IPage<Driver> selectDriverPage(IPage<Driver> page, String name, String phone, String driverLicenseType,
                                  String status, Long fleetId);

    /**
     * 根据车队ID查询司机
     */
    List<Driver> selectByFleetId(Long fleetId);

    /**
     * 根据状态查询司机
     */
    List<Driver> selectByStatus(String status);

    /**
     * 根据手机号查询司机
     */
    Driver selectByPhone(String phone);

    /**
     * 根据身份证号查询司机
     */
    Driver selectByIdNumber(String idNumber);

    /**
     * 查询在职司机
     */
    List<Driver> selectActiveDrivers();

    /**
     * 查询即将到期的驾驶证司机
     */
    List<Driver> selectLicenseExpiringDrivers(Integer days);

    /**
     * 查询即将到期的从业资格证司机
     */
    List<Driver> selectQualificationExpiringDrivers(Integer days);

    /**
     * 根据驾驶经验查询司机
     */
    List<Driver> selectByDrivingExperience(Integer minExperience, Integer maxExperience);

    /**
     * 更新司机状态
     */
    boolean updateDriverStatus(Long driverId, String status);

    /**
     * 分配车辆给司机
     */
    boolean assignVehicleToDriver(Long driverId, Long vehicleId);

    /**
     * 根据驾驶证号查询司机
     *
     * @param driverLicenseNumber 驾驶证号
     * @return 司机信息
     */
    Driver selectByDriverLicenseNumber(String driverLicenseNumber);

    /**
     * 查询可用司机
     *
     * @return 可用司机列表
     */
    List<Driver> selectAvailableDrivers();

    /**
     * 根据驾驶证类型查询司机
     *
     * @param driverLicenseType 驾驶证类型
     * @return 司机列表
     */
    List<Driver> selectByDriverLicenseType(String driverLicenseType);

    /**
     * 查询需要体检的司机
     *
     * @return 司机列表
     */
    List<Driver> selectMedicalExamRequiredDrivers();

    /**
     * 根据当前车辆ID查询司机
     *
     * @param vehicleId 车辆ID
     * @return 司机信息
     */
    Driver selectByCurrentVehicleId(Long vehicleId);

    /**
     * 根据安全评分范围查询司机
     *
     * @param minScore 最小评分
     * @param maxScore 最大评分
     * @return 司机列表
     */
    List<Driver> selectBySafetyScoreRange(Double minScore, Double maxScore);

    /**
     * 批量更新司机状态
     *
     * @param driverIds 司机ID列表
     * @param status 状态
     * @return 更新结果
     */
    boolean batchUpdateStatus(List<Long> driverIds, String status);

    /**
     * 更新司机当前车辆
     *
     * @param driverId 司机ID
     * @param vehicleId 车辆ID
     * @return 更新结果
     */
    boolean updateCurrentVehicle(Long driverId, Long vehicleId);

    /**
     * 更新司机安全评分
     *
     * @param driverId 司机ID
     * @param safetyScore 安全评分
     * @return 更新结果
     */
    boolean updateSafetyScore(Long driverId, Double safetyScore);

    /**
     * 更新司机服务评分
     *
     * @param driverId 司机ID
     * @param serviceScore 服务评分
     * @return 更新结果
     */
    boolean updateServiceScore(Long driverId, Double serviceScore);

    /**
     * 更新司机总里程
     *
     * @param driverId 司机ID
     * @param totalMileage 总里程
     * @return 更新结果
     */
    boolean updateTotalMileage(Long driverId, Integer totalMileage);

    /**
     * 增加事故次数
     *
     * @param driverId 司机ID
     * @return 更新结果
     */
    boolean incrementAccidentCount(Long driverId);

    /**
     * 增加违章次数
     *
     * @param driverId 司机ID
     * @return 更新结果
     */
    boolean incrementViolationCount(Long driverId);

    /**
     * 软删除司机
     *
     * @param driverId 司机ID
     * @return 删除结果
     */
    boolean softDeleteById(Long driverId);

    /**
     * 批量软删除司机
     *
     * @param driverIds 司机ID列表
     * @return 删除结果
     */
    boolean batchSoftDelete(List<Long> driverIds);

    /**
     * 检查身份证号是否存在
     *
     * @param idNumber 身份证号
     * @param excludeId 排除的司机ID
     * @return 是否存在
     */
    boolean checkIdNumberExists(String idNumber, Long excludeId);

    /**
     * 检查驾驶证号是否存在
     *
     * @param driverLicenseNumber 驾驶证号
     * @param excludeId 排除的司机ID
     * @return 是否存在
     */
    boolean checkDriverLicenseNumberExists(String driverLicenseNumber, Long excludeId);

    /**
     * 检查手机号是否存在
     *
     * @param phone 手机号
     * @param excludeId 排除的司机ID
     * @return 是否存在
     */
    boolean checkPhoneExists(String phone, Long excludeId);

    /**
     * 查询司机统计信息
     *
     * @return 司机统计信息
     */
    List<Driver> selectDriverStatistics();

    /**
     * 根据年龄范围查询司机
     *
     * @param minAge 最小年龄
     * @param maxAge 最大年龄
     * @return 司机列表
     */
    List<Driver> selectByAgeRange(Integer minAge, Integer maxAge);

    /**
     * 创建司机
     *
     * @param driver 司机信息
     * @return 创建结果
     */
    boolean createDriver(Driver driver);

    /**
     * 更新司机信息
     *
     * @param driver 司机信息
     * @return 更新结果
     */
    boolean updateDriver(Driver driver);

    /**
     * 根据ID获取司机详情
     *
     * @param driverId 司机ID
     * @return 司机信息
     */
    Driver getDriverById(Long driverId);

    /**
     * 验证司机信息
     *
     * @param driver 司机信息
     * @return 验证结果
     */
    boolean validateDriver(Driver driver);

    /**
     * 取消司机车辆分配
     *
     * @param driverId 司机ID
     * @return 取消结果
     */
    boolean unassignVehicle(Long driverId);
}
