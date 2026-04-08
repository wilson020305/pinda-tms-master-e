package com.itheima.pinda.service;

import com.itheima.pinda.base.R;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.resource.entity.Vehicle;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "pd-resource-direct", url = "${resource.direct.url:http://127.0.0.1:8202}", path = "/resource")
public interface ResourceDirectApi {

    @GetMapping("/driver/active")
    R<List<Driver>> selectActiveDrivers();

    @GetMapping("/vehicle/available")
    R<List<Vehicle>> selectAvailableVehicles();
}
