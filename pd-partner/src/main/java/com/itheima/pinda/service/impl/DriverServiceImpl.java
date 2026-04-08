package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.dto.DriverCreateDTO;
import com.itheima.pinda.dto.DriverQueryDTO;
import com.itheima.pinda.dto.DriverUpdateDTO;
import com.itheima.pinda.entity.Driver;
import com.itheima.pinda.enums.DriverStatus;
import com.itheima.pinda.mapper.DriverMapper;
import com.itheima.pinda.service.DriverService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 司机服务实现
 */
@Slf4j
@Service
public class DriverServiceImpl extends ServiceImpl<DriverMapper, Driver> implements DriverService {
    @Override
    public IPage<Driver> pageQuery(DriverQueryDTO queryDTO) {
        Page<Driver> page = new Page<>();
        page.setCurrent(queryDTO.getCurrent());
        page.setSize(queryDTO.getSize());
        LambdaQueryWrapper<Driver> qw = new LambdaQueryWrapper<>();
        if (queryDTO.getStatus() != null) {
            qw.eq(Driver::getStatus, queryDTO.getStatus());
        }
        if (StringUtils.hasText(queryDTO.getNameOrPhone())) {
            qw.and(q -> q.like(Driver::getName, queryDTO.getNameOrPhone())
                         .or().like(Driver::getPhone, queryDTO.getNameOrPhone()));
        }
        if (queryDTO.getFleetId() != null) {
            qw.eq(Driver::getFleetId, queryDTO.getFleetId());
        }
        qw.eq(Driver::getIsDeleted, 0);
        qw.orderByDesc(Driver::getCreateTime);
        return this.page(page, qw);
    }

    @Override
    public Long create(DriverCreateDTO dto) {
        Driver d = new Driver();
        d.setName(dto.getName());
        d.setIdNumber(dto.getIdNumber());
        d.setDriverLicenseNumber(dto.getDriverLicenseNumber());
        d.setDriverLicenseType(dto.getDriverLicenseType());
        d.setDriverLicenseExpiryDate(dto.getDriverLicenseExpiryDate());
        d.setQualificationNumber(dto.getQualificationNumber());
        d.setQualificationExpiryDate(dto.getQualificationExpiryDate());
        d.setPhone(dto.getPhone());
        d.setStatus(dto.getStatus() == null ? DriverStatus.ACTIVE : dto.getStatus());
        d.setFleetId(dto.getFleetId());
        d.setCurrentVehicleId(dto.getCurrentVehicleId());
        d.setIsDeleted(0);
        this.save(d);
        return d.getId();
    }

    @Override
    public Boolean update(DriverUpdateDTO dto) {
        Driver d = this.getById(dto.getId());
        if (d == null || (d.getIsDeleted() != null && d.getIsDeleted() == 1)) {
            return false;
        }
        if (dto.getName() != null) d.setName(dto.getName());
        if (dto.getDriverLicenseType() != null) d.setDriverLicenseType(dto.getDriverLicenseType());
        if (dto.getDriverLicenseExpiryDate() != null) d.setDriverLicenseExpiryDate(dto.getDriverLicenseExpiryDate());
        if (dto.getQualificationNumber() != null) d.setQualificationNumber(dto.getQualificationNumber());
        if (dto.getQualificationExpiryDate() != null) d.setQualificationExpiryDate(dto.getQualificationExpiryDate());
        if (dto.getPhone() != null) d.setPhone(dto.getPhone());
        if (dto.getStatus() != null) d.setStatus(dto.getStatus());
        if (dto.getFleetId() != null) d.setFleetId(dto.getFleetId());
        if (dto.getCurrentVehicleId() != null) d.setCurrentVehicleId(dto.getCurrentVehicleId());
        return this.updateById(d);
    }
}

