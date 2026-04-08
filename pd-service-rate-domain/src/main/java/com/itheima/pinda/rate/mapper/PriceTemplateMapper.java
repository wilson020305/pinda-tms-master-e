package com.itheima.pinda.rate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.rate.entity.PriceTemplate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 价格模板Mapper接口
 * 用于数据访问操作
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Mapper
public interface PriceTemplateMapper extends BaseMapper<PriceTemplate> {

    /**
     * 根据地区编码查询适用的价格模板
     * 
     * @param regionCode 地区编码
     * @return 价格模板列表
     */
    List<PriceTemplate> selectByRegionCode(@Param("regionCode") String regionCode);

    /**
     * 根据客户等级查询适用的价格模板
     * 
     * @param customerLevel 客户等级
     * @return 价格模板列表
     */
    List<PriceTemplate> selectByCustomerLevel(@Param("customerLevel") Integer customerLevel);

    /**
     * 根据货物类型查询适用的价格模板
     * 
     * @param cargoTypeCode 货物类型编码
     * @return 价格模板列表
     */
    List<PriceTemplate> selectByCargoType(@Param("cargoTypeCode") String cargoTypeCode);

    /**
     * 根据车型查询适用的价格模板
     * 
     * @param vehicleTypeCode 车型编码
     * @return 价格模板列表
     */
    List<PriceTemplate> selectByVehicleType(@Param("vehicleTypeCode") String vehicleTypeCode);

    /**
     * 查询所有启用的价格模板
     * 
     * @return 价格模板列表
     */
    List<PriceTemplate> selectAllEnabled();

    /**
     * 根据模板类型查询价格模板
     * 
     * @param templateType 模板类型
     * @return 价格模板列表
     */
    List<PriceTemplate> selectByTemplateType(@Param("templateType") Integer templateType);

    /**
     * 查询优先级最高的价格模板
     * 
     * @param regionCode 地区编码
     * @param customerLevel 客户等级
     * @param cargoTypeCode 货物类型编码
     * @param vehicleTypeCode 车型编码
     * @return 价格模板
     */
    PriceTemplate selectHighestPriorityTemplate(@Param("regionCode") String regionCode,
                                              @Param("customerLevel") Integer customerLevel,
                                              @Param("cargoTypeCode") String cargoTypeCode,
                                              @Param("vehicleTypeCode") String vehicleTypeCode);
}
