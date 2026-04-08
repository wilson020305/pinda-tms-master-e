package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.cargo.entity.Cargo;
import com.itheima.pinda.cargo.service.ICargoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 货物主数据控制器
 */
@Slf4j
@RestController
@RequestMapping("/cargo")
@Api(tags = "货物主数据管理")
public class CargoController {
    
    @Autowired
    private ICargoService cargoService;
    
    @ApiOperation("分页查询货物信息")
    @GetMapping("/page")
    public Result selectCargoPage(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("货物名称") @RequestParam(required = false) String name,
            @ApiParam("货物编码") @RequestParam(required = false) String code,
            @ApiParam("货物分类") @RequestParam(required = false) String category,
            @ApiParam("客户ID") @RequestParam(required = false) Long customerId,
            @ApiParam("状态") @RequestParam(required = false) String status) {
        
        Page<Cargo> page = new Page<>(current, size);
        IPage<Cargo> result = cargoService.selectCargoPage(page, name, code, category, customerId, status);
        
        PageResponse<Cargo> pageResponse = PageResponse.<Cargo>builder()
                .items(result.getRecords())
                .counts(result.getTotal())
                .pagesize((int) result.getSize())
                .page((int) result.getCurrent())
                .pages(result.getPages())
                .build();
        return Result.ok().put("data", pageResponse);
    }
    
    @ApiOperation("根据ID查询货物信息")
    @GetMapping("/{id}")
    public Result selectById(@ApiParam("货物ID") @PathVariable Long id) {
        Cargo cargo = cargoService.getById(id);
        return Result.ok().put("data", cargo);
    }
    
    @ApiOperation("根据客户ID查询货物")
    @GetMapping("/customer/{customerId}")
    public Result selectByCustomerId(@ApiParam("客户ID") @PathVariable Long customerId) {
        List<Cargo> cargoList = cargoService.selectByCustomerId(customerId);
        return Result.ok().put("data", cargoList);
    }
    
    @ApiOperation("根据分类查询货物")
    @GetMapping("/category/{category}")
    public Result selectByCategory(@ApiParam("货物分类") @PathVariable String category) {
        List<Cargo> cargoList = cargoService.selectByCategory(category);
        return Result.ok().put("data", cargoList);
    }
    
    @ApiOperation("根据条形码查询货物")
    @GetMapping("/barcode/{barcode}")
    public Result selectByBarcode(@ApiParam("条形码") @PathVariable String barcode) {
        Cargo cargo = cargoService.selectByBarcode(barcode);
        return Result.ok().put("data", cargo);
    }
    
    @ApiOperation("根据二维码查询货物")
    @GetMapping("/qrcode/{qrCode}")
    public Result selectByQrCode(@ApiParam("二维码") @PathVariable String qrCode) {
        Cargo cargo = cargoService.selectByQrCode(qrCode);
        return Result.ok().put("data", cargo);
    }
    
    @ApiOperation("测试JSON接收")
    @PostMapping("/test")
    public Result testJson(@RequestBody String rawJson) {
        log.info("📥 测试端点收到原始JSON: {}", rawJson);
        return Result.ok().put("data", "JSON接收成功: " + rawJson);
    }

    @ApiOperation("新增货物信息")
    @PostMapping
    public Result saveCargo(@Valid @RequestBody Cargo cargo) {
        log.info("📥 收到创建货物请求: {}", cargo);
        boolean result = cargoService.saveCargo(cargo);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("更新货物信息")
    @PutMapping("/{id}")
    public Result updateCargo(@PathVariable Long id, @Valid @RequestBody Cargo cargo) {
        log.info("📥 收到更新货物请求: ID={}, Cargo={}", id, cargo);
        // 确保货物ID与路径参数一致
        cargo.setId(id);
        boolean result = cargoService.updateCargo(cargo);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("删除货物信息")
    @DeleteMapping("/{id}")
    public Result deleteCargo(@ApiParam("货物ID") @PathVariable Long id) {
        boolean result = cargoService.deleteCargo(id);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("更新货物状态")
    @PutMapping("/{id}/status")
    public Result updateStatus(@ApiParam("货物ID") @PathVariable Long id, @ApiParam("状态") @RequestParam String status) {
        boolean result = cargoService.updateStatus(id, status);
        return Result.ok().put("data", result);
    }
    
    @ApiOperation("生成货物编码")
    @GetMapping("/generate/code")
    public Result generateCargoCode() {
        String code = cargoService.generateCargoCode();
        return Result.ok().put("data", code);
    }
    
    @ApiOperation("生成条形码")
    @GetMapping("/generate/barcode")
    public Result generateBarcode() {
        String barcode = cargoService.generateBarcode();
        return Result.ok().put("data", barcode);
    }
    
    @ApiOperation("生成二维码")
    @GetMapping("/generate/qrcode")
    public Result generateQrCode(@ApiParam("内容") @RequestParam String content) {
        String qrCode = cargoService.generateQrCode(content);
        return Result.ok().put("data", qrCode);
    }
    
    @ApiOperation("计算货物体积")
    @GetMapping("/calculate/volume")
    public Result calculateVolume(@ApiParam("长度") @RequestParam Double length,
                                    @ApiParam("宽度") @RequestParam Double width,
                                    @ApiParam("高度") @RequestParam Double height) {
        Double volume = cargoService.calculateVolume(length, width, height);
        return Result.ok().put("data", volume);
    }
    
    @ApiOperation("计算保价费用")
    @GetMapping("/calculate/insurance")
    public Result calculateInsuranceFee(@ApiParam("保价金额") @RequestParam Double insuredValue,
                                          @ApiParam("保险费率") @RequestParam Double insuranceRate) {
        Double fee = cargoService.calculateInsuranceFee(insuredValue, insuranceRate);
        return Result.ok().put("data", fee);
    }
}
