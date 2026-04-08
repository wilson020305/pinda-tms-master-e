package com.itheima.pinda.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.DTO.AppDriverQueryDTO;
import com.itheima.pinda.DTO.DriverJobDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.entity.DriverJob;

public interface IDriverJobService extends IService<DriverJob> {
    /**
     * 分页查询司机任务
     * @param dto 查询条件
     * @return 分页结果
     */
    PageResponse<DriverJobDTO> findByPage(AppDriverQueryDTO dto);
}
