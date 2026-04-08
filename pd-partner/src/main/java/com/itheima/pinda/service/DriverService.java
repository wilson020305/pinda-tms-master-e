package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.dto.DriverCreateDTO;
import com.itheima.pinda.dto.DriverQueryDTO;
import com.itheima.pinda.dto.DriverUpdateDTO;
import com.itheima.pinda.entity.Driver;

/**
 * 司机服务
 */
public interface DriverService extends IService<Driver> {
    IPage<Driver> pageQuery(DriverQueryDTO queryDTO);
    Long create(DriverCreateDTO dto);
    Boolean update(DriverUpdateDTO dto);
}

