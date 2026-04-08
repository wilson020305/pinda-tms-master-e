package com.itheima.pinda.resource.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.resource.entity.Device;
import com.itheima.pinda.resource.mapper.DeviceMapper;
import com.itheima.pinda.resource.service.IDeviceService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 设备管理服务实现类
 */
@Service
public class DeviceServiceImpl extends ServiceImpl<DeviceMapper, Device> implements IDeviceService {

    @Override
    public IPage<Device> selectDevicePage(IPage<Device> page, String deviceCode, String deviceName, String deviceType, String status, Long vehicleId) {
        return baseMapper.selectDevicePage(page, deviceCode, deviceName, deviceType, status, vehicleId);
    }

    @Override
    public List<Device> selectByVehicleId(Long vehicleId) {
        return baseMapper.selectByVehicleId(vehicleId);
    }

    @Override
    public List<Device> selectByDeviceType(String deviceType) {
        return baseMapper.selectByDeviceType(deviceType);
    }

    @Override
    public List<Device> selectByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    @Override
    public Device selectByDeviceCode(String deviceCode) {
        return baseMapper.selectByDeviceCode(deviceCode);
    }

    @Override
    public List<Device> selectNormalDevices() {
        return baseMapper.selectNormalDevices();
    }

    @Override
    public List<Device> selectMaintenanceDueDevices(Integer days) {
        return baseMapper.selectMaintenanceDueDevices(days);
    }

    @Override
    public Device selectByDeviceTypeAndVehicleId(String deviceType, Long vehicleId) {
        return baseMapper.selectByDeviceTypeAndVehicleId(deviceType, vehicleId);
    }

    @Override
    public boolean updateDeviceStatus(Long deviceId, String status) {
        Device device = getById(deviceId);
        if (device != null) {
            device.setStatus(status);
            return updateById(device);
        }
        return false;
    }

    @Override
    public boolean assignDeviceToVehicle(Long deviceId, Long vehicleId) {
        Device device = getById(deviceId);
        if (device != null) {
            device.setVehicleId(vehicleId);
            return updateById(device);
        }
        return false;
    }
}
