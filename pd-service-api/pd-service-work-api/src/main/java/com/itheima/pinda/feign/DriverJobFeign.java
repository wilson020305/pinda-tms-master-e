package com.itheima.pinda.feign;

import com.itheima.pinda.DTO.AppDriverQueryDTO;
import com.itheima.pinda.DTO.DriverJobDTO;
import com.itheima.pinda.common.utils.PageResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@FeignClient("pd-work")
@RequestMapping("/driver-job")
public interface DriverJobFeign {

    /**
     * 分页查询司机任务
     * @param dto 查询条件
     * @return 分页结果
     */
    @PostMapping("/page/app")
    PageResponse<DriverJobDTO> findByPage(@RequestBody AppDriverQueryDTO dto);
}
