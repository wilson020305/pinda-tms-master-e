package com.itheima.pinda.service;

import com.itheima.pinda.resource.entity.Driver;
import java.util.List;

public interface IDriverService {
    List<Driver> findAvailable();
}
