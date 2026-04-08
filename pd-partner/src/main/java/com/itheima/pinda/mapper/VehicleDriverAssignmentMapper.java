package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.dto.AssignmentQueryDTO;
import com.itheima.pinda.entity.VehicleDriverAssignment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 车辆-司机分配 Mapper
 */
@Mapper
public interface VehicleDriverAssignmentMapper extends BaseMapper<VehicleDriverAssignment> {
    IPage<VehicleDriverAssignment> selectPage(Page<VehicleDriverAssignment> page, @Param("query") AssignmentQueryDTO queryDTO);
}

