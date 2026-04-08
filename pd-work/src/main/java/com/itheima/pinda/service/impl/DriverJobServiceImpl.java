package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.DTO.AppDriverQueryDTO;
import com.itheima.pinda.DTO.DriverJobDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.entity.DriverJob;
import com.itheima.pinda.mapper.DriverJobMapper;
import com.itheima.pinda.service.IDriverJobService;
import org.springframework.stereotype.Service;

@Service
public class DriverJobServiceImpl extends ServiceImpl<DriverJobMapper, DriverJob> implements IDriverJobService {

    @Override
    public PageResponse<DriverJobDTO> findByPage(AppDriverQueryDTO dto) {
        IPage<DriverJobDTO> page = new Page<>(dto.getPage(), dto.getPageSize());
        baseMapper.findByPage(page, dto);
        
        return PageResponse.<DriverJobDTO>builder()
                .items(page.getRecords())
                .counts(page.getTotal())
                .page(dto.getPage())
                .pagesize(dto.getPageSize())
                .pages(page.getPages())
                .build();
    }
}
