package com.itheima.pinda.service.impl;

import com.itheima.pinda.DTO.DispatchTaskQueryDTO;
import com.itheima.pinda.DTO.ScheduleJobDTO;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.dispatch.api.DispatchApi;
import com.itheima.pinda.dispatch.api.DispatchTaskApi;
import com.itheima.pinda.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskServiceImpl implements ITaskService {

    @Autowired
    private DispatchTaskApi dispatchTaskApi;

    @Autowired
    private DispatchApi dispatchApi;

    @Override
    public Result getDispatchTaskPage(DispatchTaskQueryDTO queryDTO) {
        return dispatchTaskApi.getDispatchTaskPage(queryDTO);
    }

    @Override
    public Result createDispatch(ScheduleJobDTO jobDTO) {
        return dispatchApi.dispatch(jobDTO);
    }
}
