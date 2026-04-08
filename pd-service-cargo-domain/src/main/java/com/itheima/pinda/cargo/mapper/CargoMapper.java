package com.itheima.pinda.cargo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.cargo.entity.Cargo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 货物主数据Mapper
 */
@Mapper
public interface CargoMapper extends BaseMapper<Cargo> {
    
    /**
     * 分页查询货物信息
     */
    IPage<Cargo> selectCargoPage(Page<Cargo> page, 
                                @Param("name") String name,
                                @Param("code") String code,
                                @Param("category") String category,
                                @Param("customerId") Long customerId,
                                @Param("status") String status);
    
    /**
     * 根据客户ID查询货物
     */
    List<Cargo> selectByCustomerId(@Param("customerId") Long customerId);
    
    /**
     * 根据分类查询货物
     */
    List<Cargo> selectByCategory(@Param("category") String category);
    
    /**
     * 根据条形码查询货物
     */
    Cargo selectByBarcode(@Param("barcode") String barcode);
    
    /**
     * 根据二维码查询货物
     */
    Cargo selectByQrCode(@Param("qrCode") String qrCode);
    
    /**
     * 根据危险品等级查询货物
     */
    List<Cargo> selectByDangerLevel(@Param("dangerLevel") String dangerLevel);
    
    /**
     * 根据重量范围查询货物
     */
    List<Cargo> selectByWeightRange(@Param("minWeight") Double minWeight, 
                                   @Param("maxWeight") Double maxWeight);
    
    /**
     * 根据体积范围查询货物
     */
    List<Cargo> selectByVolumeRange(@Param("minVolume") Double minVolume, 
                                   @Param("maxVolume") Double maxVolume);
}
