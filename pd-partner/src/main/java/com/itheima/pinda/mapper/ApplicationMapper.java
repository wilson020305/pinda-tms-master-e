package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Application;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ApplicationMapper extends BaseMapper<Application> {
    IPage<Application> page(Page<Application> page,
                            @Param("name") String name,
                            @Param("type") String type,
                            @Param("status") String status);

    @Update("UPDATE pd_partner_application SET status=#{status}, review_time=NOW(), review_user_id=#{reviewUserId}, review_comment=#{reviewComment} WHERE id=#{id}")
    int review(@Param("id") Long id, @Param("status") String status,
               @Param("reviewUserId") Long reviewUserId,
               @Param("reviewComment") String reviewComment);
}

