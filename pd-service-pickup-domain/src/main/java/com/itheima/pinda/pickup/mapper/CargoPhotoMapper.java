package com.itheima.pinda.pickup.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.pickup.entity.CargoPhoto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 货物拍照Mapper
 */
@Mapper
public interface CargoPhotoMapper extends BaseMapper<CargoPhoto> {

    /**
     * 分页查询货物照片
     */
    IPage<CargoPhoto> selectPage(Page<CargoPhoto> page, @Param("params") CargoPhoto params);

    /**
     * 根据预约ID查询照片列表
     */
    List<CargoPhoto> selectByAppointmentId(@Param("appointmentId") Long appointmentId);

    /**
     * 根据照片类型查询照片列表
     */
    List<CargoPhoto> selectByPhotoType(@Param("photoType") String photoType);

    /**
     * 根据拍摄人ID查询照片列表
     */
    List<CargoPhoto> selectByPhotographerId(@Param("photographerId") Long photographerId);

    /**
     * 根据损坏程度查询照片列表
     */
    List<CargoPhoto> selectByDamageLevel(@Param("damageLevel") String damageLevel);

    /**
     * 根据处理状态查询照片列表
     */
    List<CargoPhoto> selectByProcessStatus(@Param("processStatus") String processStatus);

    /**
     * 根据时间范围查询照片列表
     */
    List<CargoPhoto> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                      @Param("endTime") LocalDateTime endTime);

    /**
     * 统计各类型照片数量
     */
    List<Object> countByPhotoType();

    /**
     * 统计各损坏程度照片数量
     */
    List<Object> countByDamageLevel();

    /**
     * 统计各处理状态照片数量
     */
    List<Object> countByProcessStatus();
}
