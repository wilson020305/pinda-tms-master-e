package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.entity.Application;
import com.itheima.pinda.enums.ApplicationStatus;

public interface ApplicationService {
    IPage<Application> page(String name, String type, String status, long current, long size);
    Long submit(Application a);
    boolean review(Long id, ApplicationStatus status, Long reviewUserId, String reviewComment);
}

