package com.itheima.pinda.pickup.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.pickup.entity.CargoPhoto;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 货物拍照Service接口
 */
public interface ICargoPhotoService extends IService<CargoPhoto> {

    /**
     * 分页查询货物照片
     */
    IPage<CargoPhoto> page(Page<CargoPhoto> page, CargoPhoto params);

    /**
     * 上传货物照片
     */
    CargoPhoto uploadPhoto(Long appointmentId, String appointmentCode, MultipartFile file, 
                          String photoType, Long photographerId, String photographerName, 
                          String shootLocation, String gpsCoordinates, String description, 
                          String damageLevel, String damageLocation);

    /**
     * 批量上传照片
     */
    List<CargoPhoto> batchUploadPhotos(Long appointmentId, String appointmentCode, 
                                      List<MultipartFile> files, String photoType, 
                                      Long photographerId, String photographerName, 
                                      String shootLocation, String gpsCoordinates, 
                                      String description, String damageLevel, String damageLocation);

    /**
     * 处理损坏照片
     */
    boolean processDamagePhoto(Long photoId, String processStatus, String processRemark);

    /**
     * 根据预约ID查询照片列表
     */
    List<CargoPhoto> getByAppointmentId(Long appointmentId);

    /**
     * 根据照片类型查询照片列表
     */
    List<CargoPhoto> getByPhotoType(String photoType);

    /**
     * 根据拍摄人ID查询照片列表
     */
    List<CargoPhoto> getByPhotographerId(Long photographerId);

    /**
     * 根据损坏程度查询照片列表
     */
    List<CargoPhoto> getByDamageLevel(String damageLevel);

    /**
     * 根据处理状态查询照片列表
     */
    List<CargoPhoto> getByProcessStatus(String processStatus);

    /**
     * 根据时间范围查询照片列表
     */
    List<CargoPhoto> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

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

    /**
     * 删除照片
     */
    boolean deletePhoto(Long photoId);

    /**
     * 压缩照片
     */
    byte[] compressPhoto(byte[] originalPhoto, int maxWidth, int maxHeight, float quality);

    /**
     * 生成缩略图
     */
    byte[] generateThumbnail(byte[] originalPhoto, int width, int height);
}
