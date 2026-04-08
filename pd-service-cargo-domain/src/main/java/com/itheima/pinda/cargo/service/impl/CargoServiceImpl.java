package com.itheima.pinda.cargo.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.cargo.entity.Cargo;
import com.itheima.pinda.cargo.mapper.CargoMapper;
import com.itheima.pinda.cargo.service.ICargoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * 货物主数据服务实现类
 */
@Slf4j
@Service
@Transactional(readOnly = true)
public class CargoServiceImpl extends ServiceImpl<CargoMapper, Cargo> implements ICargoService {
    
    @Override
    public IPage<Cargo> selectCargoPage(Page<Cargo> page, String name, String code, String category, Long customerId, String status) {
        return baseMapper.selectCargoPage(page, name, code, category, customerId, status);
    }
    
    @Override
    public List<Cargo> selectByCustomerId(Long customerId) {
        return baseMapper.selectByCustomerId(customerId);
    }
    
    @Override
    public List<Cargo> selectByCategory(String category) {
        return baseMapper.selectByCategory(category);
    }
    
    @Override
    public Cargo selectByBarcode(String barcode) {
        return baseMapper.selectByBarcode(barcode);
    }
    
    @Override
    public Cargo selectByQrCode(String qrCode) {
        return baseMapper.selectByQrCode(qrCode);
    }
    
    @Override
    public List<Cargo> selectByDangerLevel(String dangerLevel) {
        return baseMapper.selectByDangerLevel(dangerLevel);
    }
    
    @Override
    public List<Cargo> selectByWeightRange(Double minWeight, Double maxWeight) {
        return baseMapper.selectByWeightRange(minWeight, maxWeight);
    }
    
    @Override
    public List<Cargo> selectByVolumeRange(Double minVolume, Double maxVolume) {
        return baseMapper.selectByVolumeRange(minVolume, maxVolume);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveCargo(Cargo cargo) {
        // 设置默认状态
        if (cargo.getStatus() == null) {
            cargo.setStatus("ENABLED");
        }
        
        // 生成货物编码
        if (cargo.getCode() == null || cargo.getCode().isEmpty()) {
            cargo.setCode(generateCargoCode());
        }
        
        // 生成条形码
        if (cargo.getBarcode() == null || cargo.getBarcode().isEmpty()) {
            cargo.setBarcode(generateBarcode());
        }
        
        // 生成二维码
        if (cargo.getQrCode() == null || cargo.getQrCode().isEmpty()) {
            cargo.setQrCode(generateQrCode(cargo.getCode()));
        }
        
        // 计算体积
        if (cargo.getLength() != null && cargo.getWidth() != null && cargo.getHeight() != null) {
            Double volume = calculateVolume(cargo.getLength().doubleValue(), 
                                          cargo.getWidth().doubleValue(), 
                                          cargo.getHeight().doubleValue());
            cargo.setVolume(java.math.BigDecimal.valueOf(volume));
        }
        
        return save(cargo);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateCargo(Cargo cargo) {
        // 重新计算体积
        if (cargo.getLength() != null && cargo.getWidth() != null && cargo.getHeight() != null) {
            Double volume = calculateVolume(cargo.getLength().doubleValue(), 
                                          cargo.getWidth().doubleValue(), 
                                          cargo.getHeight().doubleValue());
            cargo.setVolume(java.math.BigDecimal.valueOf(volume));
        }
        
        return updateById(cargo);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteCargo(Long id) {
        return removeById(id);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(Long id, String status) {
        Cargo cargo = new Cargo();
        cargo.setId(id);
        cargo.setStatus(status);
        return updateById(cargo);
    }
    
    @Override
    public String generateCargoCode() {
        // 生成格式：CARGO + 年月日 + 6位随机数
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomStr = String.format("%06d", (int)(Math.random() * 1000000));
        return "CARGO" + dateStr + randomStr;
    }
    
    @Override
    public String generateBarcode() {
        // 生成13位条形码
        StringBuilder barcode = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            barcode.append((int)(Math.random() * 10));
        }
        // 计算校验位
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(barcode.charAt(i));
            sum += digit * (i % 2 == 0 ? 1 : 3);
        }
        int checkDigit = (10 - (sum % 10)) % 10;
        barcode.append(checkDigit);
        return barcode.toString();
    }
    
    @Override
    public String generateQrCode(String content) {
        // 简单的二维码内容生成，实际项目中可以使用专门的二维码生成库
        return "QR_" + content + "_" + UUID.randomUUID().toString().substring(0, 8);
    }
    
    @Override
    public Double calculateVolume(Double length, Double width, Double height) {
        if (length == null || width == null || height == null) {
            return 0.0;
        }
        // 转换为立方米 (cm -> m)
        return (length * width * height) / 1000000.0;
    }
    
    @Override
    public Double calculateInsuranceFee(Double insuredValue, Double insuranceRate) {
        if (insuredValue == null || insuranceRate == null) {
            return 0.0;
        }
        return insuredValue * insuranceRate;
    }
}
