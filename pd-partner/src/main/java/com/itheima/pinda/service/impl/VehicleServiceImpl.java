package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.dto.VehicleCreateDTO;
import com.itheima.pinda.dto.VehicleQueryDTO;
import com.itheima.pinda.dto.VehicleUpdateDTO;
import com.itheima.pinda.entity.Vehicle;
import com.itheima.pinda.enums.VehicleStatus;
import com.itheima.pinda.mapper.VehicleMapper;
import com.itheima.pinda.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 车辆服务实现
 */
@Slf4j
@Service
public class VehicleServiceImpl extends ServiceImpl<VehicleMapper, Vehicle> implements VehicleService {
    @Override
    public IPage<Vehicle> pageQuery(VehicleQueryDTO queryDTO) {
        Page<Vehicle> page = new Page<>();
        page.setCurrent(queryDTO.getCurrent());
        page.setSize(queryDTO.getSize());
        LambdaQueryWrapper<Vehicle> qw = new LambdaQueryWrapper<>();
        if (queryDTO.getStatus() != null) {
            qw.eq(Vehicle::getStatus, queryDTO.getStatus());
        }
        if (StringUtils.hasText(queryDTO.getPlateNoLike())) {
            qw.like(Vehicle::getPlateNumber, queryDTO.getPlateNoLike());
        }
        if (queryDTO.getFleetId() != null) {
            qw.eq(Vehicle::getFleetId, queryDTO.getFleetId());
        }
        qw.eq(Vehicle::getIsDeleted, 0);
        qw.orderByDesc(Vehicle::getCreateTime);
        return this.page(page, qw);
    }

    @Override
    public Long create(VehicleCreateDTO dto) {
        Vehicle v = new Vehicle();
        v.setPlateNumber(dto.getPlateNumber());
        v.setVehicleType(dto.getVehicleType());
        v.setBrandModel(dto.getBrandModel());
        v.setLoadCapacity(dto.getLoadCapacity());
        v.setVolume(dto.getVolume());
        v.setLength(dto.getLength());
        v.setWidth(dto.getWidth());
        v.setHeight(dto.getHeight());
        v.setStatus(dto.getStatus() == null ? VehicleStatus.AVAILABLE : dto.getStatus());
        v.setFleetId(dto.getFleetId());
        v.setCurrentDriverId(dto.getCurrentDriverId());
        v.setInsuranceExpiryDate(dto.getInsuranceExpiryDate());
        v.setInspectionExpiryDate(dto.getInspectionExpiryDate());
        v.setIsDeleted(0);
        this.save(v);
        return v.getId();
    }

    @Override
    public Boolean update(VehicleUpdateDTO dto) {
        Vehicle v = this.getById(dto.getId());
        if (v == null || (v.getIsDeleted() != null && v.getIsDeleted() == 1)) {
            return false;
        }
        if (dto.getVehicleType() != null) v.setVehicleType(dto.getVehicleType());
        if (dto.getBrandModel() != null) v.setBrandModel(dto.getBrandModel());
        if (dto.getLoadCapacity() != null) v.setLoadCapacity(dto.getLoadCapacity());
        if (dto.getVolume() != null) v.setVolume(dto.getVolume());
        if (dto.getLength() != null) v.setLength(dto.getLength());
        if (dto.getWidth() != null) v.setWidth(dto.getWidth());
        if (dto.getHeight() != null) v.setHeight(dto.getHeight());
        if (dto.getStatus() != null) v.setStatus(dto.getStatus());
        if (dto.getFleetId() != null) v.setFleetId(dto.getFleetId());
        if (dto.getCurrentDriverId() != null) v.setCurrentDriverId(dto.getCurrentDriverId());
        if (dto.getInsuranceExpiryDate() != null) v.setInsuranceExpiryDate(dto.getInsuranceExpiryDate());
        if (dto.getInspectionExpiryDate() != null) v.setInspectionExpiryDate(dto.getInspectionExpiryDate());
        return this.updateById(v);
    }
}

