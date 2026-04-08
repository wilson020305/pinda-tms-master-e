package com.itheima.pinda.cargo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.cargo.entity.CargoCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 货物分类Mapper接口
 */
@Mapper
public interface CargoCategoryMapper extends BaseMapper<CargoCategory> {
}
