package com.itheima.pinda.resource.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.resource.entity.Device;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 设备管理Mapper接口
 */
@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

    /**
     * 分页查询设备
     */
    IPage<Device> selectDevicePage(IPage<Device> page, @Param("deviceCode") String deviceCode,
                                 @Param("deviceName") String deviceName, @Param("deviceType") String deviceType,
                                 @Param("status") String status, @Param("vehicleId") Long vehicleId);

    /**
     * 根据车辆ID查询设备
     */
    List<Device> selectByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 根据设备类型查询设备
     */
    List<Device> selectByDeviceType(@Param("deviceType") String deviceType);

    /**
     * 根据状态查询设备
     */
    List<Device> selectByStatus(@Param("status") String status);

    /**
     * 根据设备编号查询设备
     */
    Device selectByDeviceCode(@Param("deviceCode") String deviceCode);

    /**
     * 查询正常设备
     */
    List<Device> selectNormalDevices();

    /**
     * 查询即将需要维护的设备
     */
    List<Device> selectMaintenanceDueDevices(@Param("days") Integer days);

    /**
     * 根据设备类型和车辆ID查询设备
     */
    Device selectByDeviceTypeAndVehicleId(@Param("deviceType") String deviceType, @Param("vehicleId") Long vehicleId);
}
