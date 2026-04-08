package com.itheima.pinda.service.impl;

import com.itheima.pinda.base.R;
import com.itheima.pinda.resource.entity.Vehicle;
import com.itheima.pinda.service.IVehicleService;
import com.itheima.pinda.service.ResourceDirectApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("aggregationVehicleService")
public class VehicleServiceImpl implements IVehicleService {

    @Autowired
    private ResourceDirectApi resourceApi;

    @Override
    public List<Vehicle> findAvailable() {
        R<List<Vehicle>> result = resourceApi.selectAvailableVehicles();
        if (result.getIsSuccess() && result.getData() != null) {
            return result.getData();
        }
        return new ArrayList<>();
    }
}
