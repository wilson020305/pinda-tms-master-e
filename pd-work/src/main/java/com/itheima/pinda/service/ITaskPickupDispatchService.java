package com.itheima.pinda.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.DTO.AppCourierQueryDTO;
import com.itheima.pinda.DTO.TaskPickupDispatchDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.entity.TaskPickupDispatch;

public interface ITaskPickupDispatchService extends IService<TaskPickupDispatch> {
    /**
     * 分页查询快递员任务
     * @param dto 查询条件
     * @return 分页结果
     */
    PageResponse<TaskPickupDispatchDTO> findByPage(AppCourierQueryDTO dto);
}
