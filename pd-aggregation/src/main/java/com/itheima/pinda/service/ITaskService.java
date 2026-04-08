package com.itheima.pinda.service;

import com.itheima.pinda.DTO.DispatchTaskQueryDTO;
import com.itheima.pinda.DTO.ScheduleJobDTO;
import com.itheima.pinda.common.utils.Result;

public interface ITaskService {
    Result getDispatchTaskPage(DispatchTaskQueryDTO queryDTO);
    Result createDispatch(ScheduleJobDTO jobDTO);
}
