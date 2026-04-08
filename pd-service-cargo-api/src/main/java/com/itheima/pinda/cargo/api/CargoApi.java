package com.itheima.pinda.cargo.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.base.R;
import com.itheima.pinda.cargo.entity.Cargo;
import com.itheima.pinda.cargo.service.ICargoService;
import com.itheima.pinda.common.utils.PageResponse;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 货物主数据Controller
 */
@Slf4j
@RestController
@RequestMapping("/cargo-api")
@Api(tags = "货物主数据API")
public class CargoApi {

    @Autowired
    private ICargoService cargoService;
    
    @ApiOperation("分页查询货物信息")
    @GetMapping("/page")
    public R<PageResponse<Cargo>> selectCargoPage(@RequestParam("current") Integer current,
                                                 @RequestParam("size") Integer size,
                                                 @RequestParam(value = "name", required = false) String name,
                                                 @RequestParam(value = "code", required = false) String code,
                                                 @RequestParam(value = "category", required = false) String category,
                                                 @RequestParam(value = "customerId", required = false) Long customerId,
                                                 @RequestParam(value = "status", required = false) String status) {
        try {
            Page<Cargo> page = new Page<>(current, size);
            IPage<Cargo> pageResult = cargoService.selectCargoPage(page, name, code, category, customerId, status);
            
            PageResponse<Cargo> pageResponse = PageResponse.<Cargo>builder()
                    .counts(pageResult.getTotal())
                    .pages(pageResult.getPages())
                    .page((int) pageResult.getCurrent())
                    .pagesize((int) pageResult.getSize())
                    .items(pageResult.getRecords())
                    .build();
                    
            return R.success(pageResponse);
        } catch (Exception e) {
            log.error("分页查询货物信息失败", e);
            return R.fail("分页查询货物信息失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("根据ID查询货物信息")
    @GetMapping("/{id}")
    public R<Cargo> selectById(@ApiParam("货物ID") @PathVariable("id") Long id) {
        try {
            Cargo cargo = cargoService.getById(id);
            if (cargo == null) {
                return R.fail("货物不存在");
            }
            return R.success(cargo);
        } catch (Exception e) {
            log.error("根据ID查询货物信息失败", e);
            return R.fail("查询货物信息失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("根据客户ID查询货物")
    @GetMapping("/customer/{customerId}")
    public R<List<Cargo>> selectByCustomerId(@ApiParam("客户ID") @PathVariable("customerId") Long customerId) {
        try {
            List<Cargo> cargoList = cargoService.selectByCustomerId(customerId);
            return R.success(cargoList);
        } catch (Exception e) {
            log.error("根据客户ID查询货物失败", e);
            return R.fail("查询货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("根据分类查询货物")
    @GetMapping("/category/{category}")
    public R<List<Cargo>> selectByCategory(@ApiParam("货物分类") @PathVariable("category") String category) {
        try {
            List<Cargo> cargoList = cargoService.selectByCategory(category);
            return R.success(cargoList);
        } catch (Exception e) {
            log.error("根据分类查询货物失败", e);
            return R.fail("查询货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("根据条形码查询货物")
    @GetMapping("/barcode/{barcode}")
    public R<Cargo> selectByBarcode(@ApiParam("条形码") @PathVariable("barcode") String barcode) {
        try {
            Cargo cargo = cargoService.selectByBarcode(barcode);
            if (cargo == null) {
                return R.fail("未找到对应条形码的货物");
            }
            return R.success(cargo);
        } catch (Exception e) {
            log.error("根据条形码查询货物失败", e);
            return R.fail("查询货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("根据二维码查询货物")
    @GetMapping("/qrcode/{qrCode}")
    public R<Cargo> selectByQrCode(@ApiParam("二维码") @PathVariable("qrCode") String qrCode) {
        try {
            Cargo cargo = cargoService.selectByQrCode(qrCode);
            if (cargo == null) {
                return R.fail("未找到对应二维码的货物");
            }
            return R.success(cargo);
        } catch (Exception e) {
            log.error("根据二维码查询货物失败", e);
            return R.fail("查询货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("新增货物信息")
    @PostMapping
    public R<Boolean> saveCargo(@Valid @RequestBody Cargo cargo) {
        try {
            boolean result = cargoService.saveCargo(cargo);
            return result ? R.success(true, "新增货物成功") : R.fail("新增货物失败");
        } catch (Exception e) {
            log.error("新增货物信息失败", e);
            return R.fail("新增货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("更新货物信息")
    @PutMapping
    public R<Boolean> updateCargo(@Valid @RequestBody Cargo cargo) {
        try {
            if (cargo.getId() == null) {
                return R.fail("货物ID不能为空");
            }
            boolean result = cargoService.updateCargo(cargo);
            return result ? R.success(true, "更新货物成功") : R.fail("更新货物失败");
        } catch (Exception e) {
            log.error("更新货物信息失败", e);
            return R.fail("更新货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("删除货物信息")
    @DeleteMapping("/{id}")
    public R<Boolean> deleteCargo(@ApiParam("货物ID") @PathVariable("id") Long id) {
        try {
            boolean result = cargoService.deleteCargo(id);
            return result ? R.success(true, "删除货物成功") : R.fail("删除货物失败");
        } catch (Exception e) {
            log.error("删除货物信息失败", e);
            return R.fail("删除货物失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("更新货物状态")
    @PutMapping("/{id}/status")
    public R<Boolean> updateStatus(@ApiParam("货物ID") @PathVariable("id") Long id,
                                  @ApiParam("状态") @RequestParam("status") String status) {
        try {
            boolean result = cargoService.updateStatus(id, status);
            return result ? R.success(true, "更新状态成功") : R.fail("更新状态失败");
        } catch (Exception e) {
            log.error("更新货物状态失败", e);
            return R.fail("更新状态失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("生成货物编码")
    @GetMapping("/generate/code")
    public R<String> generateCargoCode() {
        try {
            String code = cargoService.generateCargoCode();
            return R.success(code);
        } catch (Exception e) {
            log.error("生成货物编码失败", e);
            return R.fail("生成编码失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("生成条形码")
    @GetMapping("/generate/barcode")
    public R<String> generateBarcode() {
        try {
            String barcode = cargoService.generateBarcode();
            return R.success(barcode);
        } catch (Exception e) {
            log.error("生成条形码失败", e);
            return R.fail("生成条形码失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("生成二维码")
    @GetMapping("/generate/qrcode")
    public R<String> generateQrCode(@ApiParam("内容") @RequestParam("content") String content) {
        try {
            String qrCode = cargoService.generateQrCode(content);
            return R.success(qrCode);
        } catch (Exception e) {
            log.error("生成二维码失败", e);
            return R.fail("生成二维码失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("计算货物体积")
    @GetMapping("/calculate/volume")
    public R<Double> calculateVolume(@ApiParam("长度") @RequestParam("length") Double length,
                                    @ApiParam("宽度") @RequestParam("width") Double width,
                                    @ApiParam("高度") @RequestParam("height") Double height) {
        try {
            Double volume = cargoService.calculateVolume(length, width, height);
            return R.success(volume);
        } catch (Exception e) {
            log.error("计算货物体积失败", e);
            return R.fail("计算体积失败: " + e.getMessage());
        }
    }
    
    @ApiOperation("计算保价费用")
    @GetMapping("/calculate/insurance")
    public R<Double> calculateInsuranceFee(@ApiParam("保价金额") @RequestParam("insuredValue") Double insuredValue,
                                          @ApiParam("保险费率") @RequestParam("insuranceRate") Double insuranceRate) {
        try {
            Double insuranceFee = cargoService.calculateInsuranceFee(insuredValue, insuranceRate);
            return R.success(insuranceFee);
        } catch (Exception e) {
            log.error("计算保价费用失败", e);
            return R.fail("计算保价费用失败: " + e.getMessage());
        }
    }

}
