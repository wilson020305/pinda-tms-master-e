package com.itheima.pinda.cargo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.cargo.entity.Cargo;

import java.util.List;

/**
 * 货物主数据服务接口
 */
public interface ICargoService extends IService<Cargo> {
    
    /**
     * 分页查询货物信息
     */
    IPage<Cargo> selectCargoPage(Page<Cargo> page, String name, String code, String category, Long customerId, String status);
    
    /**
     * 根据客户ID查询货物
     */
    List<Cargo> selectByCustomerId(Long customerId);
    
    /**
     * 根据分类查询货物
     */
    List<Cargo> selectByCategory(String category);
    
    /**
     * 根据条形码查询货物
     */
    Cargo selectByBarcode(String barcode);
    
    /**
     * 根据二维码查询货物
     */
    Cargo selectByQrCode(String qrCode);
    
    /**
     * 根据危险品等级查询货物
     */
    List<Cargo> selectByDangerLevel(String dangerLevel);
    
    /**
     * 根据重量范围查询货物
     */
    List<Cargo> selectByWeightRange(Double minWeight, Double maxWeight);
    
    /**
     * 根据体积范围查询货物
     */
    List<Cargo> selectByVolumeRange(Double minVolume, Double maxVolume);
    
    /**
     * 保存货物信息
     */
    boolean saveCargo(Cargo cargo);
    
    /**
     * 更新货物信息
     */
    boolean updateCargo(Cargo cargo);
    
    /**
     * 删除货物信息
     */
    boolean deleteCargo(Long id);
    
    /**
     * 更新货物状态
     */
    boolean updateStatus(Long id, String status);
    
    /**
     * 生成货物编码
     */
    String generateCargoCode();
    
    /**
     * 生成条形码
     */
    String generateBarcode();
    
    /**
     * 生成二维码
     */
    String generateQrCode(String content);
    
    /**
     * 计算货物体积
     */
    Double calculateVolume(Double length, Double width, Double height);
    
    /**
     * 计算保价费用
     */
    Double calculateInsuranceFee(Double insuredValue, Double insuranceRate);
}
