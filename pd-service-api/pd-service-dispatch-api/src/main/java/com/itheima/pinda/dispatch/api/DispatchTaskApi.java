package com.itheima.pinda.dispatch.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.DTO.DispatchTaskCreateDTO;
import com.itheima.pinda.DTO.DispatchTaskQueryDTO;
import com.itheima.pinda.DTO.DispatchTaskVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "pd-dispatch", path = "/dispatch", contextId = "dispatchTask")
public interface DispatchTaskApi {

    @PostMapping("/task")
    Result createDispatchTask(@RequestBody DispatchTaskCreateDTO createDTO);

    @PostMapping("/task/{taskId}/execute")
    Result executeDispatchTask(@PathVariable("taskId") Long taskId);

    @GetMapping("/task/page")
    Result getDispatchTaskPage(@SpringQueryMap DispatchTaskQueryDTO queryDTO);
    
    @GetMapping("/task/{taskId}")
    Result getDispatchTaskDetail(@PathVariable("taskId") Long taskId);
}
