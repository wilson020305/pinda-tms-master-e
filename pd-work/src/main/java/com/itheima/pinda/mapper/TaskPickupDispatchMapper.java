package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.DTO.AppCourierQueryDTO;
import com.itheima.pinda.DTO.TaskPickupDispatchDTO;
import com.itheima.pinda.entity.TaskPickupDispatch;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

@Component
@Mapper
public interface TaskPickupDispatchMapper extends BaseMapper<TaskPickupDispatch> {
    /**
     * 分页查询快递员任务
     * @param page 分页参数
     * @param dto 查询条件
     * @return 任务分页数据
     */
    IPage<TaskPickupDispatchDTO> findByPage(IPage<TaskPickupDispatchDTO> page, @Param("params") AppCourierQueryDTO dto);
}
