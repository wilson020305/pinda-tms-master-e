package com.itheima.pinda.resource.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.resource.entity.Fleet;

import java.util.List;

/**
 * 车队管理服务接口
 */
public interface IFleetService extends IService<Fleet> {

    /**
     * 分页查询车队
     *
     * @param page 分页参数
     * @param fleetName 车队名称
     * @param fleetCode 车队编码
     * @param fleetType 车队类型
     * @param status 状态
     * @param managerName 负责人姓名
     * @param province 省份
     * @param city 城市
     * @return 车队分页列表
     */
    IPage<Fleet> selectFleetPage(IPage<Fleet> page, String fleetName, String fleetCode, String fleetType,
                                String status, String managerName, String province, String city);

    /**
     * 根据车队类型查询车队
     */
    List<Fleet> selectByFleetType(String fleetType);

    /**
     * 根据状态查询车队
     */
    List<Fleet> selectByStatus(String status);

    /**
     * 根据车队编码查询车队
     */
    Fleet selectByFleetCode(String fleetCode);

    /**
     * 查询活跃车队
     */
    List<Fleet> selectActiveFleets();

    /**
     * 更新车队车辆数量
     */
    boolean updateVehicleCount(Long fleetId, Integer vehicleCount);

    /**
     * 更新车队司机数量
     */
    boolean updateDriverCount(Long fleetId, Integer driverCount);

    /**
     * 更新车队状态
     */
    boolean updateFleetStatus(Long fleetId, String status);

    /**
     * 根据负责人电话查询车队
     *
     * @param managerPhone 负责人电话
     * @return 车队列表
     */
    List<Fleet> selectByManagerPhone(String managerPhone);

    /**
     * 根据地区查询车队
     *
     * @param province 省份
     * @param city 城市
     * @param district 区县
     * @return 车队列表
     */
    List<Fleet> selectByLocation(String province, String city, String district);

    /**
     * 查询车队统计信息
     *
     * @return 车队统计信息
     */
    List<Fleet> selectFleetStatistics();

    /**
     * 批量更新车队状态
     *
     * @param fleetIds 车队ID列表
     * @param status 状态
     * @return 更新结果
     */
    boolean batchUpdateStatus(List<Long> fleetIds, String status);

    /**
     * 查询可用车队列表
     *
     * @return 可用车队列表
     */
    List<Fleet> selectAvailableFleets();

    /**
     * 根据营业执照号查询车队
     *
     * @param businessLicense 营业执照号
     * @return 车队信息
     */
    Fleet selectByBusinessLicense(String businessLicense);

    /**
     * 查询车队详情（包含车辆和司机统计）
     *
     * @param fleetId 车队ID
     * @return 车队详情
     */
    Fleet selectFleetDetailById(Long fleetId);

    /**
     * 软删除车队
     *
     * @param fleetId 车队ID
     * @return 删除结果
     */
    boolean softDeleteById(Long fleetId);

    /**
     * 批量软删除车队
     *
     * @param fleetIds 车队ID列表
     * @return 删除结果
     */
    boolean batchSoftDelete(List<Long> fleetIds);

    /**
     * 检查车队编码是否存在
     *
     * @param fleetCode 车队编码
     * @param excludeId 排除的车队ID
     * @return 是否存在
     */
    boolean checkFleetCodeExists(String fleetCode, Long excludeId);

    /**
     * 检查营业执照号是否存在
     *
     * @param businessLicense 营业执照号
     * @param excludeId 排除的车队ID
     * @return 是否存在
     */
    boolean checkBusinessLicenseExists(String businessLicense, Long excludeId);

    /**
     * 创建车队
     *
     * @param fleet 车队信息
     * @return 创建结果
     */
    boolean createFleet(Fleet fleet);

    /**
     * 更新车队信息
     *
     * @param fleet 车队信息
     * @return 更新结果
     */
    boolean updateFleet(Fleet fleet);

    /**
     * 根据ID获取车队详情
     *
     * @param fleetId 车队ID
     * @return 车队信息
     */
    Fleet getFleetById(Long fleetId);

    /**
     * 验证车队信息
     *
     * @param fleet 车队信息
     * @return 验证结果
     */
    boolean validateFleet(Fleet fleet);
}
