package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.dto.VehicleCreateDTO;
import com.itheima.pinda.dto.VehicleQueryDTO;
import com.itheima.pinda.dto.VehicleUpdateDTO;
import com.itheima.pinda.entity.Vehicle;

/**
 * 车辆服务
 */
public interface VehicleService extends IService<Vehicle> {
    IPage<Vehicle> pageQuery(VehicleQueryDTO queryDTO);
    Long create(VehicleCreateDTO dto);
    Boolean update(VehicleUpdateDTO dto);
}

