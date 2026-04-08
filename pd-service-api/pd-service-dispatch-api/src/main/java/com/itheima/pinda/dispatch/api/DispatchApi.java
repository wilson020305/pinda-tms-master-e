package com.itheima.pinda.dispatch.api;

import com.itheima.pinda.DTO.ScheduleJobDTO;
import com.itheima.pinda.common.utils.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 智能调度Feign客户端
 */
@FeignClient(name = "pd-dispatch", path = "/schedule", contextId = "dispatch")
public interface DispatchApi {

    /**
     * 保存或修改调度任务
     */
    @PostMapping("dispatch")
    Result dispatch(@RequestBody ScheduleJobDTO dto);
}
