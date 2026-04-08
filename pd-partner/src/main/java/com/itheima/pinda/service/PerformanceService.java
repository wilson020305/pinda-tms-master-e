package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.entity.Performance;

public interface PerformanceService {
    IPage<Performance> pageByPartner(Long partnerId, String period, String level, long current, long size);
    Long create(Performance p);
    boolean update(Performance p);
    boolean remove(Long id);
}

