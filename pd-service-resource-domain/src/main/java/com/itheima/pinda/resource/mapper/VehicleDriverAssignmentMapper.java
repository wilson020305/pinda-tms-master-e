package com.itheima.pinda.resource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.resource.entity.VehicleDriverAssignment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 车辆司机分配Mapper接口
 */
@Mapper
public interface VehicleDriverAssignmentMapper extends BaseMapper<VehicleDriverAssignment> {

    /**
     * 分页查询分配记录
     *
     * @param page 分页参数
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @param status 状态
     * @param fleetId 车队ID
     * @return 分配记录分页列表
     */
    IPage<VehicleDriverAssignment> selectAssignmentPage(IPage<VehicleDriverAssignment> page,
                                                       @Param("vehicleId") Long vehicleId,
                                                       @Param("driverId") Long driverId,
                                                       @Param("status") String status,
                                                       @Param("fleetId") Long fleetId);

    /**
     * 根据车辆ID查询当前分配记录
     *
     * @param vehicleId 车辆ID
     * @return 分配记录
     */
    VehicleDriverAssignment selectCurrentByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询当前分配记录
     *
     * @param driverId 司机ID
     * @return 分配记录
     */
    VehicleDriverAssignment selectCurrentByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据车辆ID查询分配历史
     *
     * @param vehicleId 车辆ID
     * @return 分配历史列表
     */
    List<VehicleDriverAssignment> selectHistoryByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据司机ID查询分配历史
     *
     * @param driverId 司机ID
     * @return 分配历史列表
     */
    List<VehicleDriverAssignment> selectHistoryByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据车队ID查询分配记录
     *
     * @param fleetId 车队ID
     * @return 分配记录列表
     */
    List<VehicleDriverAssignment> selectByFleetId(@Param("fleetId") Long fleetId);

    /**
     * 根据状态查询分配记录
     *
     * @param status 状态
     * @return 分配记录列表
     */
    List<VehicleDriverAssignment> selectByStatus(@Param("status") String status);

    /**
     * 查询活跃的分配记录
     *
     * @return 活跃分配记录列表
     */
    List<VehicleDriverAssignment> selectActiveAssignments();

    /**
     * 批量更新分配状态
     *
     * @param assignmentIds 分配记录ID列表
     * @param status 状态
     * @return 更新结果
     */
    int batchUpdateStatus(@Param("assignmentIds") List<Long> assignmentIds, @Param("status") String status);

    /**
     * 检查车辆是否已分配
     *
     * @param vehicleId 车辆ID
     * @return 分配记录数量
     */
    int checkVehicleAssigned(@Param("vehicleId") Long vehicleId);

    /**
     * 检查司机是否已分配车辆
     *
     * @param driverId 司机ID
     * @return 分配记录数量
     */
    int checkDriverAssigned(@Param("driverId") Long driverId);

    /**
     * 结束车辆的当前分配
     *
     * @param vehicleId 车辆ID
     * @param endDate 结束日期
     * @param endReason 结束原因
     * @param endedBy 结束人员ID
     * @return 更新结果
     */
    int endCurrentAssignmentByVehicleId(@Param("vehicleId") Long vehicleId,
                                       @Param("endDate") LocalDate endDate,
                                       @Param("endReason") String endReason,
                                       @Param("endedBy") Long endedBy);

    /**
     * 结束司机的当前分配
     *
     * @param driverId 司机ID
     * @param endDate 结束日期
     * @param endReason 结束原因
     * @param endedBy 结束人员ID
     * @return 更新结果
     */
    int endCurrentAssignmentByDriverId(@Param("driverId") Long driverId,
                                      @Param("endDate") LocalDate endDate,
                                      @Param("endReason") String endReason,
                                      @Param("endedBy") Long endedBy);

    /**
     * 查询分配统计信息
     *
     * @return 分配统计信息
     */
    List<VehicleDriverAssignment> selectAssignmentStatistics();

    /**
     * 根据日期范围查询分配记录
     *
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 分配记录列表
     */
    List<VehicleDriverAssignment> selectByDateRange(@Param("startDate") LocalDate startDate,
                                                   @Param("endDate") LocalDate endDate);

    /**
     * 软删除分配记录
     *
     * @param assignmentId 分配记录ID
     * @return 删除结果
     */
    int softDeleteById(@Param("assignmentId") Long assignmentId);

    /**
     * 批量软删除分配记录
     *
     * @param assignmentIds 分配记录ID列表
     * @return 删除结果
     */
    int batchSoftDelete(@Param("assignmentIds") List<Long> assignmentIds);

    /**
     * 结束分配关系
     *
     * @param assignmentId 分配记录ID
     * @param endDate 结束日期
     * @param endReason 结束原因
     * @param endedBy 结束人员ID
     * @return 结束结果
     */
    int endAssignment(@Param("assignmentId") Long assignmentId,
                     @Param("endDate") LocalDate endDate,
                     @Param("endReason") String endReason,
                     @Param("endedBy") Long endedBy);

    /**
     * 查询即将到期的分配记录
     *
     * @param days 天数
     * @return 即将到期的分配记录列表
     */
    List<VehicleDriverAssignment> selectExpiringAssignments(@Param("days") Integer days);

    /**
     * 查询可用车辆（未分配或可共享）
     *
     * @param vehicleType 车辆类型
     * @param loadCapacityMin 最小载重
     * @return 可用车辆列表
     */
    List<VehicleDriverAssignment> selectAvailableVehicles(@Param("vehicleType") String vehicleType,
                                                         @Param("loadCapacityMin") Double loadCapacityMin);

    /**
     * 获取司机的车辆使用统计
     *
     * @param driverId 司机ID
     * @return 使用统计信息
     */
    List<VehicleDriverAssignment> selectDriverVehicleUsageStats(@Param("driverId") Long driverId);

    /**
     * 获取车辆的司机使用统计
     *
     * @param vehicleId 车辆ID
     * @return 使用统计信息
     */
    List<VehicleDriverAssignment> selectVehicleDriverUsageStats(@Param("vehicleId") Long vehicleId);

    /**
     * 更新分配记录的使用统计
     *
     * @param assignmentId 分配记录ID
     * @param usageMileage 使用里程
     * @param fuelConsumption 燃油消耗
     * @param maintenanceCount 维护次数
     * @param accidentCount 事故次数
     * @param violationCount 违章次数
     * @return 更新结果
     */
    int updateUsageStats(@Param("assignmentId") Long assignmentId,
                        @Param("usageMileage") Integer usageMileage,
                        @Param("fuelConsumption") Double fuelConsumption,
                        @Param("maintenanceCount") Integer maintenanceCount,
                        @Param("accidentCount") Integer accidentCount,
                        @Param("violationCount") Integer violationCount);

    /**
     * 更新分配评分
     *
     * @param assignmentId 分配记录ID
     * @param rating 评分
     * @param evaluation 评价内容
     * @return 更新结果
     */
    int updateRating(@Param("assignmentId") Long assignmentId,
                    @Param("rating") Double rating,
                    @Param("evaluation") String evaluation);

    /**
     * 查询重复分配记录
     *
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @param excludeId 排除的记录ID
     * @return 重复记录数量
     */
    int checkDuplicateAssignment(@Param("vehicleId") Long vehicleId,
                                @Param("driverId") Long driverId,
                                @Param("excludeId") Long excludeId);
}
