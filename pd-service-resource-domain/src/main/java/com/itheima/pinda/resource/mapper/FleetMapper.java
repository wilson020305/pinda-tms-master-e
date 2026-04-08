package com.itheima.pinda.resource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.resource.entity.Fleet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 车队管理Mapper接口
 */
@Mapper
public interface FleetMapper extends BaseMapper<Fleet> {

    /**
     * 分页查询车队列表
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
    IPage<Fleet> selectFleetPage(IPage<Fleet> page,
                                @Param("fleetName") String fleetName,
                                @Param("fleetCode") String fleetCode,
                                @Param("fleetType") String fleetType,
                                @Param("status") String status,
                                @Param("managerName") String managerName,
                                @Param("province") String province,
                                @Param("city") String city);

    /**
     * 根据车队类型查询车队
     */
    List<Fleet> selectByFleetType(@Param("fleetType") String fleetType);

    /**
     * 根据状态查询车队
     */
    List<Fleet> selectByStatus(@Param("status") String status);

    /**
     * 根据车队编码查询车队
     */
    Fleet selectByFleetCode(@Param("fleetCode") String fleetCode);

    /**
     * 查询活跃车队
     */
    List<Fleet> selectActiveFleets();

    /**
     * 更新车队车辆数量
     */
    int updateVehicleCount(@Param("fleetId") Long fleetId, @Param("vehicleCount") Integer vehicleCount);

    /**
     * 更新车队司机数量
     */
    int updateDriverCount(@Param("fleetId") Long fleetId, @Param("driverCount") Integer driverCount);

    /**
     * 根据负责人电话查询车队
     *
     * @param managerPhone 负责人电话
     * @return 车队列表
     */
    List<Fleet> selectByManagerPhone(@Param("managerPhone") String managerPhone);

    /**
     * 根据地区查询车队
     *
     * @param province 省份
     * @param city 城市
     * @param district 区县
     * @return 车队列表
     */
    List<Fleet> selectByLocation(@Param("province") String province,
                                @Param("city") String city,
                                @Param("district") String district);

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
    int batchUpdateStatus(@Param("fleetIds") List<Long> fleetIds, @Param("status") String status);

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
    Fleet selectByBusinessLicense(@Param("businessLicense") String businessLicense);

    /**
     * 查询车队详情（包含车辆和司机统计）
     *
     * @param fleetId 车队ID
     * @return 车队详情
     */
    Fleet selectFleetDetailById(@Param("fleetId") Long fleetId);

    /**
     * 软删除车队
     *
     * @param fleetId 车队ID
     * @return 删除结果
     */
    int softDeleteById(@Param("fleetId") Long fleetId);

    /**
     * 批量软删除车队
     *
     * @param fleetIds 车队ID列表
     * @return 删除结果
     */
    int batchSoftDelete(@Param("fleetIds") List<Long> fleetIds);

    /**
     * 检查车队编码是否存在
     *
     * @param fleetCode 车队编码
     * @param excludeId 排除的车队ID
     * @return 是否存在
     */
    int checkFleetCodeExists(@Param("fleetCode") String fleetCode, @Param("excludeId") Long excludeId);

    /**
     * 检查营业执照号是否存在
     *
     * @param businessLicense 营业执照号
     * @param excludeId 排除的车队ID
     * @return 是否存在
     */
    int checkBusinessLicenseExists(@Param("businessLicense") String businessLicense, @Param("excludeId") Long excludeId);
}
