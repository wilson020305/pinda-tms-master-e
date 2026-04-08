package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Application;
import com.itheima.pinda.enums.ApplicationStatus;
import com.itheima.pinda.mapper.ApplicationMapper;
import com.itheima.pinda.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationMapper applicationMapper;

    @Override
    public IPage<Application> page(String name, String type, String status, long current, long size) {
        Page<Application> page = new Page<>(current, size);
        return applicationMapper.page(page, name, type, status);
    }

    @Override
    public Long submit(Application a) {
        applicationMapper.insert(a);
        return a.getId();
    }

    @Override
    public boolean review(Long id, ApplicationStatus status, Long reviewUserId, String reviewComment) {
        return applicationMapper.review(id, status.getCode(), reviewUserId, reviewComment) > 0;
    }
}

