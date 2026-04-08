package com.itheima.pinda.init;

import com.itheima.pinda.entity.ScheduleJobEntity;
import com.itheima.pinda.mapper.ScheduleJobMapper;
import com.itheima.pinda.utils.ScheduleUtils;
import lombok.extern.slf4j.Slf4j;
import org.quartz.CronTrigger;
import org.quartz.Scheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 在项目启动时初始化定时任务
 */
@Component
@Slf4j
public class DispatchCommandLineRunner implements CommandLineRunner {
    @Autowired
    private Scheduler scheduler;
    @Autowired
    private ScheduleJobMapper scheduleJobMapper;

    @Override
    public void run(String... args) throws Exception {
        try {
            log.info("开始进行定时任务初始化...");
            List<ScheduleJobEntity> list = scheduleJobMapper.selectList(null);
            for (ScheduleJobEntity scheduleJobEntity : list) {
                CronTrigger cronTrigger = ScheduleUtils.getCronTrigger(scheduler, scheduleJobEntity.getId());
                if (cronTrigger == null) {
                    ScheduleUtils.createScheduleJob(scheduler, scheduleJobEntity);
                } else {
                    ScheduleUtils.updateScheduleJob(scheduler, scheduleJobEntity);
                }
            }
        } catch (Exception e) {
            log.error("定时任务初始化失败，跳过初始化并继续启动服务", e);
        }
    }
}
