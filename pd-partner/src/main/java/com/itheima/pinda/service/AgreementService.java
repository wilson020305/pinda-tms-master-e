package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.entity.Agreement;
import com.itheima.pinda.enums.AgreementStatus;

public interface AgreementService {
    IPage<Agreement> pageByPartner(Long partnerId, String type, String status, long current, long size);
    Long create(Agreement a);
    boolean update(Agreement a);
    boolean remove(Long id);
    boolean changeStatus(Long id, AgreementStatus status);
}

