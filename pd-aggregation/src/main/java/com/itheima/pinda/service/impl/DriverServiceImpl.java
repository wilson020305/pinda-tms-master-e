package com.itheima.pinda.service.impl;

import com.itheima.pinda.base.R;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.service.IDriverService;
import com.itheima.pinda.service.ResourceDirectApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("aggregationDriverService")
public class DriverServiceImpl implements IDriverService {

    @Autowired
    private ResourceDirectApi resourceApi;

    @Override
    public List<Driver> findAvailable() {
        R<List<Driver>> result = resourceApi.selectActiveDrivers();
        if (result.getIsSuccess() && result.getData() != null) {
            return result.getData();
        }
        return new ArrayList<>();
    }
}
