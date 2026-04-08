package com.itheima.pinda.resource.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.resource.entity.Device;

import java.util.List;

/**
 * 设备管理服务接口
 */
public interface IDeviceService extends IService<Device> {

    /**
     * 分页查询设备
     */
    IPage<Device> selectDevicePage(IPage<Device> page, String deviceCode, String deviceName, String deviceType, String status, Long vehicleId);

    /**
     * 根据车辆ID查询设备
     */
    List<Device> selectByVehicleId(Long vehicleId);

    /**
     * 根据设备类型查询设备
     */
    List<Device> selectByDeviceType(String deviceType);

    /**
     * 根据状态查询设备
     */
    List<Device> selectByStatus(String status);

    /**
     * 根据设备编号查询设备
     */
    Device selectByDeviceCode(String deviceCode);

    /**
     * 查询正常设备
     */
    List<Device> selectNormalDevices();

    /**
     * 查询即将需要维护的设备
     */
    List<Device> selectMaintenanceDueDevices(Integer days);

    /**
     * 根据设备类型和车辆ID查询设备
     */
    Device selectByDeviceTypeAndVehicleId(String deviceType, Long vehicleId);

    /**
     * 更新设备状态
     */
    boolean updateDeviceStatus(Long deviceId, String status);

    /**
     * 分配设备到车辆
     */
    boolean assignDeviceToVehicle(Long deviceId, Long vehicleId);
}
