package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.dto.AssignmentCreateDTO;
import com.itheima.pinda.dto.AssignmentQueryDTO;
import com.itheima.pinda.entity.VehicleDriverAssignment;

public interface AssignmentService extends IService<VehicleDriverAssignment> {
    Long assign(AssignmentCreateDTO dto);
    Boolean unassign(Long assignmentId);
    IPage<VehicleDriverAssignment> pageQuery(AssignmentQueryDTO queryDTO);
}

