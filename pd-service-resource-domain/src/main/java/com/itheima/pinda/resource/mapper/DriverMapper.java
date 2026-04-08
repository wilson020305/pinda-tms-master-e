package com.itheima.pinda.resource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.resource.entity.Driver;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 司机档案Mapper接口
 */
@Mapper
public interface DriverMapper extends BaseMapper<Driver> {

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
    IPage<Driver> selectDriverPage(IPage<Driver> page,
                                  @Param("name") String name,
                                  @Param("phone") String phone,
                                  @Param("driverLicenseType") String driverLicenseType,
                                  @Param("status") String status,
                                  @Param("fleetId") Long fleetId);

    /**
     * 根据车队ID查询司机
     */
    List<Driver> selectByFleetId(@Param("fleetId") Long fleetId);

    /**
     * 根据状态查询司机
     */
    List<Driver> selectByStatus(@Param("status") String status);

    /**
     * 根据手机号查询司机
     */
    Driver selectByPhone(@Param("phone") String phone);

    /**
     * 根据身份证号查询司机
     */
    Driver selectByIdNumber(@Param("idNumber") String idNumber);

    /**
     * 查询在职司机
     */
    List<Driver> selectActiveDrivers();

    /**
     * 查询即将到期的驾驶证司机
     */
    List<Driver> selectLicenseExpiringDrivers(@Param("days") Integer days);

    /**
     * 查询即将到期的从业资格证司机
     */
    List<Driver> selectQualificationExpiringDrivers(@Param("days") Integer days);

    /**
     * 根据驾驶经验查询司机
     */
    List<Driver> selectByDrivingExperience(@Param("minExperience") Integer minExperience,
                                         @Param("maxExperience") Integer maxExperience);

    /**
     * 根据驾驶证号查询司机
     *
     * @param driverLicenseNumber 驾驶证号
     * @return 司机信息
     */
    Driver selectByDriverLicenseNumber(@Param("driverLicenseNumber") String driverLicenseNumber);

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
    List<Driver> selectByDriverLicenseType(@Param("driverLicenseType") String driverLicenseType);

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
    Driver selectByCurrentVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据安全评分范围查询司机
     *
     * @param minScore 最小评分
     * @param maxScore 最大评分
     * @return 司机列表
     */
    List<Driver> selectBySafetyScoreRange(@Param("minScore") Double minScore,
                                         @Param("maxScore") Double maxScore);

    /**
     * 批量更新司机状态
     *
     * @param driverIds 司机ID列表
     * @param status 状态
     * @return 更新结果
     */
    int batchUpdateStatus(@Param("driverIds") List<Long> driverIds, @Param("status") String status);

    /**
     * 更新司机当前车辆
     *
     * @param driverId 司机ID
     * @param vehicleId 车辆ID
     * @return 更新结果
     */
    int updateCurrentVehicle(@Param("driverId") Long driverId, @Param("vehicleId") Long vehicleId);

    /**
     * 更新司机安全评分
     *
     * @param driverId 司机ID
     * @param safetyScore 安全评分
     * @return 更新结果
     */
    int updateSafetyScore(@Param("driverId") Long driverId, @Param("safetyScore") Double safetyScore);

    /**
     * 更新司机服务评分
     *
     * @param driverId 司机ID
     * @param serviceScore 服务评分
     * @return 更新结果
     */
    int updateServiceScore(@Param("driverId") Long driverId, @Param("serviceScore") Double serviceScore);

    /**
     * 更新司机总里程
     *
     * @param driverId 司机ID
     * @param totalMileage 总里程
     * @return 更新结果
     */
    int updateTotalMileage(@Param("driverId") Long driverId, @Param("totalMileage") Integer totalMileage);

    /**
     * 增加事故次数
     *
     * @param driverId 司机ID
     * @return 更新结果
     */
    int incrementAccidentCount(@Param("driverId") Long driverId);

    /**
     * 增加违章次数
     *
     * @param driverId 司机ID
     * @return 更新结果
     */
    int incrementViolationCount(@Param("driverId") Long driverId);

    /**
     * 软删除司机
     *
     * @param driverId 司机ID
     * @return 删除结果
     */
    int softDeleteById(@Param("driverId") Long driverId);

    /**
     * 批量软删除司机
     *
     * @param driverIds 司机ID列表
     * @return 删除结果
     */
    int batchSoftDelete(@Param("driverIds") List<Long> driverIds);

    /**
     * 检查身份证号是否存在
     *
     * @param idNumber 身份证号
     * @param excludeId 排除的司机ID
     * @return 是否存在
     */
    int checkIdNumberExists(@Param("idNumber") String idNumber, @Param("excludeId") Long excludeId);

    /**
     * 检查驾驶证号是否存在
     *
     * @param driverLicenseNumber 驾驶证号
     * @param excludeId 排除的司机ID
     * @return 是否存在
     */
    int checkDriverLicenseNumberExists(@Param("driverLicenseNumber") String driverLicenseNumber,
                                      @Param("excludeId") Long excludeId);

    /**
     * 检查手机号是否存在
     *
     * @param phone 手机号
     * @param excludeId 排除的司机ID
     * @return 是否存在
     */
    int checkPhoneExists(@Param("phone") String phone, @Param("excludeId") Long excludeId);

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
    List<Driver> selectByAgeRange(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);

    /**
     * 查询生日在指定日期范围内的司机
     *
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 司机列表
     */
    List<Driver> selectByBirthDateRange(@Param("startDate") LocalDate startDate,
                                       @Param("endDate") LocalDate endDate);
}
