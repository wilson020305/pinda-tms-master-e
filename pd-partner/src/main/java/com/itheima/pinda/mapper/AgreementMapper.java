package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Agreement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AgreementMapper extends BaseMapper<Agreement> {
    IPage<Agreement> pageByPartner(Page<Agreement> page,
                                   @Param("partnerId") Long partnerId,
                                   @Param("type") String type,
                                   @Param("status") String status);

    int changeStatus(@Param("id") Long id, @Param("status") String status);
}

