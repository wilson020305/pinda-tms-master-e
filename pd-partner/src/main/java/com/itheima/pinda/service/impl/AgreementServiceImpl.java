package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Agreement;
import com.itheima.pinda.enums.AgreementStatus;
import com.itheima.pinda.mapper.AgreementMapper;
import com.itheima.pinda.service.AgreementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AgreementServiceImpl implements AgreementService {

    @Autowired
    private AgreementMapper agreementMapper;

    @Override
    public IPage<Agreement> pageByPartner(Long partnerId, String type, String status, long current, long size) {
        Page<Agreement> page = new Page<>(current, size);
        return agreementMapper.pageByPartner(page, partnerId, type, status);
    }

    @Override
    public Long create(Agreement a) {
        agreementMapper.insert(a);
        return a.getId();
    }

    @Override
    public boolean update(Agreement a) {
        return agreementMapper.updateById(a) > 0;
    }

    @Override
    public boolean remove(Long id) {
        return agreementMapper.deleteById(id) > 0;
    }

    @Override
    public boolean changeStatus(Long id, AgreementStatus status) {
        return agreementMapper.changeStatus(id, status.getCode()) > 0;
    }
}

