package com.itheima.pinda.resource.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.resource.entity.VehicleDriverAssignment;

import java.time.LocalDate;
import java.util.List;

/**
 * 车辆司机分配服务接口
 */
public interface IVehicleDriverAssignmentService extends IService<VehicleDriverAssignment> {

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
                                                       Long vehicleId, Long driverId, 
                                                       String status, Long fleetId);

    /**
     * 分配车辆给司机
     *
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @param assignmentDate 分配日期
     * @param remark 备注
     * @return 分配结果
     */
    boolean assignVehicleToDriver(Long vehicleId, Long driverId, LocalDate assignmentDate, String remark);

    /**
     * 取消车辆司机分配
     *
     * @param vehicleId 车辆ID
     * @param driverId 司机ID
     * @return 取消结果
     */
    boolean unassignVehicleFromDriver(Long vehicleId, Long driverId);

    /**
     * 根据车辆ID查询当前分配记录
     *
     * @param vehicleId 车辆ID
     * @return 分配记录
     */
    VehicleDriverAssignment getCurrentAssignmentByVehicleId(Long vehicleId);

    /**
     * 根据司机ID查询当前分配记录
     *
     * @param driverId 司机ID
     * @return 分配记录
     */
    VehicleDriverAssignment getCurrentAssignmentByDriverId(Long driverId);

    /**
     * 根据车辆ID查询分配历史
     *
     * @param vehicleId 车辆ID
     * @return 分配历史列表
     */
    List<VehicleDriverAssignment> getAssignmentHistoryByVehicleId(Long vehicleId);

    /**
     * 根据司机ID查询分配历史
     *
     * @param driverId 司机ID
     * @return 分配历史列表
     */
    List<VehicleDriverAssignment> getAssignmentHistoryByDriverId(Long driverId);

    /**
     * 根据车队ID查询分配记录
     *
     * @param fleetId 车队ID
     * @return 分配记录列表
     */
    List<VehicleDriverAssignment> getAssignmentsByFleetId(Long fleetId);

    /**
     * 根据状态查询分配记录
     *
     * @param status 状态
     * @return 分配记录列表
     */
    List<VehicleDriverAssignment> getAssignmentsByStatus(String status);

    /**
     * 查询活跃的分配记录
     *
     * @return 活跃分配记录列表
     */
    List<VehicleDriverAssignment> getActiveAssignments();

    /**
     * 批量更新分配状态
     *
     * @param assignmentIds 分配记录ID列表
     * @param status 状态
     * @return 更新结果
     */
    boolean batchUpdateStatus(List<Long> assignmentIds, String status);

    /**
     * 检查车辆是否已分配
     *
     * @param vehicleId 车辆ID
     * @return 是否已分配
     */
    boolean isVehicleAssigned(Long vehicleId);

    /**
     * 检查司机是否已分配车辆
     *
     * @param driverId 司机ID
     * @return 是否已分配
     */
    boolean isDriverAssigned(Long driverId);

    /**
     * 转移车辆分配
     *
     * @param vehicleId 车辆ID
     * @param fromDriverId 原司机ID
     * @param toDriverId 新司机ID
     * @param transferDate 转移日期
     * @param remark 备注
     * @return 转移结果
     */
    boolean transferVehicleAssignment(Long vehicleId, Long fromDriverId, Long toDriverId, 
                                     LocalDate transferDate, String remark);

    /**
     * 查询分配统计信息
     *
     * @return 分配统计信息
     */
    List<VehicleDriverAssignment> getAssignmentStatistics();

    /**
     * 根据日期范围查询分配记录
     *
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 分配记录列表
     */
    List<VehicleDriverAssignment> getAssignmentsByDateRange(LocalDate startDate, LocalDate endDate);

    /**
     * 验证分配信息
     *
     * @param assignment 分配信息
     * @return 验证结果
     */
    boolean validateAssignment(VehicleDriverAssignment assignment);

    /**
     * 创建分配记录
     *
     * @param assignment 分配信息
     * @return 创建结果
     */
    boolean createAssignment(VehicleDriverAssignment assignment);

    /**
     * 更新分配记录
     *
     * @param assignment 分配信息
     * @return 更新结果
     */
    boolean updateAssignment(VehicleDriverAssignment assignment);

    /**
     * 根据ID获取分配记录详情
     *
     * @param assignmentId 分配记录ID
     * @return 分配记录信息
     */
    VehicleDriverAssignment getAssignmentById(Long assignmentId);

    /**
     * 软删除分配记录
     *
     * @param assignmentId 分配记录ID
     * @return 删除结果
     */
    boolean softDeleteById(Long assignmentId);

    /**
     * 批量软删除分配记录
     *
     * @param assignmentIds 分配记录ID列表
     * @return 删除结果
     */
    boolean batchSoftDelete(List<Long> assignmentIds);

    /**
     * 结束分配关系
     *
     * @param assignmentId 分配记录ID
     * @param endDate 结束日期
     * @param remark 备注
     * @return 结束结果
     */
    boolean endAssignment(Long assignmentId, LocalDate endDate, String remark);

    /**
     * 查询即将到期的分配记录
     *
     * @param days 天数
     * @return 即将到期的分配记录列表
     */
    List<VehicleDriverAssignment> getExpiringAssignments(Integer days);

    /**
     * 自动分配车辆给司机
     *
     * @param driverId 司机ID
     * @param vehicleType 车辆类型要求
     * @param loadCapacityMin 最小载重要求
     * @return 分配结果
     */
    boolean autoAssignVehicle(Long driverId, String vehicleType, Double loadCapacityMin);

    /**
     * 获取司机的车辆使用统计
     *
     * @param driverId 司机ID
     * @return 使用统计信息
     */
    List<VehicleDriverAssignment> getDriverVehicleUsageStats(Long driverId);

    /**
     * 获取车辆的司机使用统计
     *
     * @param vehicleId 车辆ID
     * @return 使用统计信息
     */
    List<VehicleDriverAssignment> getVehicleDriverUsageStats(Long vehicleId);
}
