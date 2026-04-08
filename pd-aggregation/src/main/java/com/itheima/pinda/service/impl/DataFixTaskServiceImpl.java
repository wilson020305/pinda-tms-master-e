package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.DataFixTask;
import com.itheima.pinda.mapper.DataFixTaskMapper;
import com.itheima.pinda.service.IDataFixTaskService;
import org.springframework.stereotype.Service;

@Service
public class DataFixTaskServiceImpl extends ServiceImpl<DataFixTaskMapper, DataFixTask> implements IDataFixTaskService {
}
