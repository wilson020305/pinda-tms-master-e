package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.DTO.AppDriverQueryDTO;
import com.itheima.pinda.DTO.DriverJobDTO;
import com.itheima.pinda.entity.DriverJob;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

@Component
@Mapper
public interface DriverJobMapper extends BaseMapper<DriverJob> {
    /**
     * 分页查询司机任务
     * @param page 分页参数
     * @param dto 查询条件
     * @return 任务分页数据
     */
    IPage<DriverJobDTO> findByPage(IPage<DriverJobDTO> page, @Param("params") AppDriverQueryDTO dto);
}
