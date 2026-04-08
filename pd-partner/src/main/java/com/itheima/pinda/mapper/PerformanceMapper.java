package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Performance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PerformanceMapper extends BaseMapper<Performance> {
    IPage<Performance> pageByPartner(Page<Performance> page,
                                     @Param("partnerId") Long partnerId,
                                     @Param("period") String period,
                                     @Param("level") String level);
}

