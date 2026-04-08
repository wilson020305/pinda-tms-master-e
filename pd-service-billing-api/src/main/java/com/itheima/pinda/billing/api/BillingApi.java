package com.itheima.pinda.billing.api;

import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.billing.entity.BillingRecord;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 计费与结算Feign客户端
 *
 * @author itheima
 * @since 2024-01-01
 */
@FeignClient(name = "pd-billing", path = "/billing")
public interface BillingApi {

    @GetMapping("/{id}")
    BillingRecord getBillingRecordById(@PathVariable("id") Long id);

    @GetMapping("/list")
    List<BillingRecord> getAllBillingRecords();

    @PostMapping("/calculate")
    Map<String, Object> calculateOrderPrice(@RequestBody OrderDTO orderDTO);
}
