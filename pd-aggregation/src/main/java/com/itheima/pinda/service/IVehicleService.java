package com.itheima.pinda.service;

import com.itheima.pinda.resource.entity.Vehicle;
import java.util.List;

public interface IVehicleService {
    List<Vehicle> findAvailable();
}
