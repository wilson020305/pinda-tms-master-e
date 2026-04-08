package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.SystemParam;
import com.itheima.pinda.mapper.SystemParamMapper;
import com.itheima.pinda.service.ISystemParamService;
import org.springframework.stereotype.Service;

@Service
public class SystemParamServiceImpl extends ServiceImpl<SystemParamMapper, SystemParam> implements ISystemParamService {
}
