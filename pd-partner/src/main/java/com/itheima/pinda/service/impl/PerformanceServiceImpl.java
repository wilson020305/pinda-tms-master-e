package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Performance;
import com.itheima.pinda.mapper.PerformanceMapper;
import com.itheima.pinda.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PerformanceServiceImpl implements PerformanceService {

    @Autowired
    private PerformanceMapper performanceMapper;

    @Override
    public IPage<Performance> pageByPartner(Long partnerId, String period, String level, long current, long size) {
        Page<Performance> page = new Page<>(current, size);
        return performanceMapper.pageByPartner(page, partnerId, period, level);
    }

    @Override
    public Long create(Performance p) {
        performanceMapper.insert(p);
        return p.getId();
    }

    @Override
    public boolean update(Performance p) {
        return performanceMapper.updateById(p) > 0;
    }

    @Override
    public boolean remove(Long id) {
        return performanceMapper.deleteById(id) > 0;
    }
}

