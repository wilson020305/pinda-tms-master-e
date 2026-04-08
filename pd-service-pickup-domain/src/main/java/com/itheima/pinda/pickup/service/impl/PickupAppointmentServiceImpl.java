package com.itheima.pinda.pickup.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.pickup.entity.PickupAppointment;
import com.itheima.pinda.pickup.mapper.PickupAppointmentMapper;
import com.itheima.pinda.pickup.service.IPickupAppointmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 提货预约Service实现类
 */
@Slf4j
@Service
@Transactional
public class PickupAppointmentServiceImpl extends ServiceImpl<PickupAppointmentMapper, PickupAppointment> 
    implements IPickupAppointmentService {

    @Override
    public IPage<PickupAppointment> page(Page<PickupAppointment> page, PickupAppointment params) {
        return baseMapper.selectPage(page, params);
    }

    @Override
    public PickupAppointment createAppointment(PickupAppointment appointment) {
        // 生成预约编号
        appointment.setAppointmentCode(generateAppointmentCode());
        appointment.setStatus("PENDING");
        appointment.setCreateTime(LocalDateTime.now());
        
        // 检查时间冲突
        if (checkTimeConflict(appointment.getCustomerId(), appointment.getAppointmentTime(), null)) {
            throw new RuntimeException("该时间段已有预约，请选择其他时间");
        }
        
        save(appointment);
        return appointment;
    }

    @Override
    public PickupAppointment updateAppointment(PickupAppointment appointment) {
        PickupAppointment existing = getById(appointment.getId());
        if (existing == null) {
            throw new RuntimeException("预约不存在");
        }
        
        // 检查时间冲突
        if (checkTimeConflict(appointment.getCustomerId(), appointment.getAppointmentTime(), appointment.getId())) {
            throw new RuntimeException("该时间段已有预约，请选择其他时间");
        }
        
        appointment.setUpdateTime(LocalDateTime.now());
        updateById(appointment);
        return appointment;
    }

    @Override
    public boolean cancelAppointment(Long id, String reason) {
        PickupAppointment appointment = getById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }
        
        if (!"PENDING".equals(appointment.getStatus()) && !"CONFIRMED".equals(appointment.getStatus())) {
            throw new RuntimeException("当前状态不允许取消");
        }
        
        appointment.setStatus("CANCELLED");
        appointment.setRemark(reason);
        appointment.setUpdateTime(LocalDateTime.now());
        
        return updateById(appointment);
    }

    @Override
    public boolean confirmAppointment(Long id, Long driverId, Long vehicleId) {
        PickupAppointment appointment = getById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }
        
        if (!"PENDING".equals(appointment.getStatus())) {
            throw new RuntimeException("当前状态不允许确认");
        }
        
        appointment.setStatus("CONFIRMED");
        appointment.setDriverId(driverId);
        appointment.setVehicleId(vehicleId);
        appointment.setUpdateTime(LocalDateTime.now());
        
        return updateById(appointment);
    }

    @Override
    public boolean completeAppointment(Long id, LocalDateTime actualPickupTime) {
        PickupAppointment appointment = getById(id);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }
        
        if (!"CONFIRMED".equals(appointment.getStatus())) {
            throw new RuntimeException("当前状态不允许完成");
        }
        
        appointment.setStatus("COMPLETED");
        appointment.setActualPickupTime(actualPickupTime);
        appointment.setUpdateTime(LocalDateTime.now());
        
        return updateById(appointment);
    }

    @Override
    public List<PickupAppointment> getByCustomerId(Long customerId) {
        return baseMapper.selectByCustomerId(customerId);
    }

    @Override
    public List<PickupAppointment> getByDriverId(Long driverId) {
        return baseMapper.selectByDriverId(driverId);
    }

    @Override
    public List<PickupAppointment> getByStatus(String status) {
        return baseMapper.selectByStatus(status);
    }

    @Override
    public List<PickupAppointment> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        return baseMapper.selectByTimeRange(startTime, endTime);
    }

    @Override
    public PickupAppointment getByAppointmentCode(String appointmentCode) {
        return baseMapper.selectByAppointmentCode(appointmentCode);
    }

    @Override
    public String generateAppointmentCode() {
        // 生成格式：PK + 年月日 + 6位序号
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String prefix = "PK" + dateStr;
        
        // 查询当天最大序号
        LambdaQueryWrapper<PickupAppointment> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(PickupAppointment::getAppointmentCode, prefix)
               .orderByDesc(PickupAppointment::getAppointmentCode)
               .last("LIMIT 1");
        
        PickupAppointment lastAppointment = getOne(wrapper);
        int sequence = 1;
        if (lastAppointment != null) {
            String lastCode = lastAppointment.getAppointmentCode();
            if (lastCode.length() >= 16) {
                String sequenceStr = lastCode.substring(14);
                try {
                    sequence = Integer.parseInt(sequenceStr) + 1;
                } catch (NumberFormatException e) {
                    sequence = 1;
                }
            }
        }
        
        return prefix + String.format("%06d", sequence);
    }

    @Override
    public List<Object> countByStatus() {
        return baseMapper.countByStatus();
    }

    @Override
    public List<Object> countByCustomer(LocalDateTime startDate, LocalDateTime endDate) {
        return baseMapper.countByCustomer(startDate, endDate);
    }

    @Override
    public boolean checkTimeConflict(Long customerId, LocalDateTime appointmentTime, Long excludeId) {
        LambdaQueryWrapper<PickupAppointment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PickupAppointment::getCustomerId, customerId)
               .ne(PickupAppointment::getStatus, "CANCELLED")
               .ne(PickupAppointment::getStatus, "COMPLETED");
        
        if (excludeId != null) {
            wrapper.ne(PickupAppointment::getId, excludeId);
        }
        
        // 检查时间冲突（前后2小时）
        LocalDateTime startTime = appointmentTime.minusHours(2);
        LocalDateTime endTime = appointmentTime.plusHours(2);
        
        wrapper.and(w -> w.between(PickupAppointment::getAppointmentTime, startTime, endTime)
                        .or()
                        .between(PickupAppointment::getExpectedPickupTime, startTime, endTime));
        
        return count(wrapper) > 0;
    }
}
