package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.dto.AssignmentCreateDTO;
import com.itheima.pinda.dto.AssignmentQueryDTO;
import com.itheima.pinda.entity.Driver;
import com.itheima.pinda.entity.Vehicle;
import com.itheima.pinda.entity.VehicleDriverAssignment;
import com.itheima.pinda.mapper.VehicleDriverAssignmentMapper;
import com.itheima.pinda.service.AssignmentService;
import com.itheima.pinda.service.DriverService;
import com.itheima.pinda.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class AssignmentServiceImpl extends ServiceImpl<VehicleDriverAssignmentMapper, VehicleDriverAssignment> implements AssignmentService {

    @Autowired
    private VehicleService vehicleService;
    @Autowired
    private DriverService driverService;

    @Override
    public Long assign(AssignmentCreateDTO dto) {
        // 关闭车辆/司机现有 ACTIVE 关系
        LambdaQueryWrapper<VehicleDriverAssignment> closeQw = new LambdaQueryWrapper<>();
        closeQw.eq(VehicleDriverAssignment::getVehicleId, dto.getVehicleId())
               .eq(VehicleDriverAssignment::getStatus, "ACTIVE");
        VehicleDriverAssignment exist = this.getOne(closeQw, false);
        if (exist != null) {
            exist.setStatus("INACTIVE");
            exist.setUnassignmentDate(LocalDateTime.now());
            this.updateById(exist);
        }
        // 新建 assignment
        VehicleDriverAssignment a = new VehicleDriverAssignment();
        a.setVehicleId(dto.getVehicleId());
        a.setDriverId(dto.getDriverId());
        a.setAssignmentDate(LocalDateTime.now());
        a.setAssignmentType("MANUAL");
        a.setStatus("ACTIVE");
        a.setRemark(dto.getRemark());
        this.save(a);
        // 更新车辆与司机当前字段
        Vehicle v = vehicleService.getById(dto.getVehicleId());
        if (v != null) {
            v.setCurrentDriverId(dto.getDriverId());
            vehicleService.updateById(v);
        }
        Driver d = driverService.getById(dto.getDriverId());
        if (d != null) {
            d.setCurrentVehicleId(dto.getVehicleId());
            driverService.updateById(d);
        }
        return a.getId();
    }

    @Override
    public Boolean unassign(Long assignmentId) {
        VehicleDriverAssignment a = this.getById(assignmentId);
        if (a == null || "INACTIVE".equals(a.getStatus())) {
            return false;
        }
        a.setStatus("INACTIVE");
        a.setUnassignmentDate(LocalDateTime.now());
        boolean ok = this.updateById(a);
        // 清理 Vehicle/Driver 当前绑定
        Vehicle v = vehicleService.getById(a.getVehicleId());
        if (v != null && v.getCurrentDriverId() != null && v.getCurrentDriverId().equals(a.getDriverId())) {
            v.setCurrentDriverId(null);
            vehicleService.updateById(v);
        }
        Driver d = driverService.getById(a.getDriverId());
        if (d != null && d.getCurrentVehicleId() != null && d.getCurrentVehicleId().equals(a.getVehicleId())) {
            d.setCurrentVehicleId(null);
            driverService.updateById(d);
        }
        return ok;
    }

    @Override
    public IPage<VehicleDriverAssignment> pageQuery(AssignmentQueryDTO queryDTO) {
        Page<VehicleDriverAssignment> page = new Page<>();
        page.setCurrent(queryDTO.getCurrent());
        page.setSize(queryDTO.getSize());
        LambdaQueryWrapper<VehicleDriverAssignment> qw = new LambdaQueryWrapper<>();
        if (queryDTO.getVehicleId() != null) qw.eq(VehicleDriverAssignment::getVehicleId, queryDTO.getVehicleId());
        if (queryDTO.getDriverId() != null) qw.eq(VehicleDriverAssignment::getDriverId, queryDTO.getDriverId());
        if (queryDTO.getStatus() != null) qw.eq(VehicleDriverAssignment::getStatus, queryDTO.getStatus());
        qw.orderByDesc(VehicleDriverAssignment::getAssignmentDate);
        return this.page(page, qw);
    }
}

