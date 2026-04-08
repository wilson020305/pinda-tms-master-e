package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.Task;
import com.itheima.pinda.mapper.TaskMapper;
import com.itheima.pinda.service.ITaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 任务服务实现类
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Slf4j
@Service
@Transactional
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements ITaskService {

    @Override
    public boolean createTask(Task task) {
        try {
            // 设置默认值
            if (task.getStatus() == null) {
                task.setStatus(Task.STATUS_PENDING);
            }
            if (task.getPriority() == null) {
                task.setPriority(Task.PRIORITY_NORMAL);
            }
            if (task.getRetryCount() == null) {
                task.setRetryCount(0);
            }
            if (task.getMaxRetryCount() == null) {
                task.setMaxRetryCount(3);
            }
            if (task.getProgress() == null) {
                task.setProgress(0);
            }
            
            task.setCreateTime(LocalDateTime.now());
            task.setUpdateTime(LocalDateTime.now());
            task.setDeleted(0);
            
            return save(task);
        } catch (Exception e) {
            log.error("创建任务失败", e);
            return false;
        }
    }

    @Override
    public boolean assignTask(String taskId, String assigneeId, String assigneeName) {
        try {
            Task task = new Task();
            task.setId(taskId);
            task.setAssigneeId(assigneeId);
            task.setAssigneeName(assigneeName);
            task.setUpdateTime(LocalDateTime.now());
            return updateById(task);
        } catch (Exception e) {
            log.error("分配任务失败", e);
            return false;
        }
    }

    @Override
    public boolean startTask(String taskId, String executorId, String executorName) {
        try {
            Task task = getById(taskId);
            if (task == null) {
                log.error("任务不存在: {}", taskId);
                return false;
            }
            
            if (!Task.STATUS_PENDING.equals(task.getStatus())) {
                log.error("任务状态不正确，无法开始执行: {}", task.getStatus());
                return false;
            }
            
            task.startExecution();
            task.setExecutorId(executorId);
            task.setExecutorName(executorName);
            task.setUpdateTime(LocalDateTime.now());
            
            return updateById(task);
        } catch (Exception e) {
            log.error("开始执行任务失败", e);
            return false;
        }
    }

    @Override
    public boolean completeTask(String taskId, String outputResult) {
        try {
            Task task = getById(taskId);
            if (task == null) {
                log.error("任务不存在: {}", taskId);
                return false;
            }
            
            task.completeTask();
            task.setOutputResult(outputResult);
            task.setUpdateTime(LocalDateTime.now());
            
            return updateById(task);
        } catch (Exception e) {
            log.error("完成任务失败", e);
            return false;
        }
    }

    @Override
    public boolean failTask(String taskId, String errorMessage) {
        try {
            Task task = getById(taskId);
            if (task == null) {
                log.error("任务不存在: {}", taskId);
                return false;
            }
            
            task.failTask(errorMessage);
            task.setUpdateTime(LocalDateTime.now());
            
            return updateById(task);
        } catch (Exception e) {
            log.error("任务失败处理失败", e);
            return false;
        }
    }

    @Override
    public boolean cancelTask(String taskId, String reason) {
        try {
            Task task = getById(taskId);
            if (task == null) {
                log.error("任务不存在: {}", taskId);
                return false;
            }
            
            task.cancelTask();
            task.setErrorMessage(reason);
            task.setUpdateTime(LocalDateTime.now());
            
            return updateById(task);
        } catch (Exception e) {
            log.error("取消任务失败", e);
            return false;
        }
    }

    @Override
    public boolean pauseTask(String taskId) {
        try {
            Task task = new Task();
            task.setId(taskId);
            task.setStatus(Task.STATUS_PAUSED);
            task.setUpdateTime(LocalDateTime.now());
            return updateById(task);
        } catch (Exception e) {
            log.error("暂停任务失败", e);
            return false;
        }
    }

    @Override
    public boolean resumeTask(String taskId) {
        try {
            Task task = new Task();
            task.setId(taskId);
            task.setStatus(Task.STATUS_RUNNING);
            task.setUpdateTime(LocalDateTime.now());
            return updateById(task);
        } catch (Exception e) {
            log.error("恢复任务失败", e);
            return false;
        }
    }

    @Override
    public boolean retryTask(String taskId) {
        try {
            Task task = getById(taskId);
            if (task == null) {
                log.error("任务不存在: {}", taskId);
                return false;
            }
            
            if (!task.canRetry()) {
                log.error("任务不能重试: {}", taskId);
                return false;
            }
            
            task.incrementRetryCount();
            task.setStatus(Task.STATUS_PENDING);
            task.setErrorMessage(null);
            task.setActualEndTime(null);
            task.setUpdateTime(LocalDateTime.now());
            
            return updateById(task);
        } catch (Exception e) {
            log.error("重试任务失败", e);
            return false;
        }
    }

    @Override
    public Task getTaskDetail(String taskId) {
        return getById(taskId);
    }

    @Override
    public IPage<Task> getTasksPage(Page<Task> page, String name, String status, String type, String assigneeId) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0);
        
        if (StringUtils.hasText(name)) {
            wrapper.like(Task::getName, name);
        }
        if (StringUtils.hasText(status)) {
            wrapper.eq(Task::getStatus, status);
        }
        if (StringUtils.hasText(type)) {
            wrapper.eq(Task::getType, type);
        }
        if (StringUtils.hasText(assigneeId)) {
            wrapper.eq(Task::getAssigneeId, assigneeId);
        }
        
        wrapper.orderByDesc(Task::getPriority).orderByDesc(Task::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    public List<Task> getTasksByWorkflowInstance(String workflowInstanceId) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0)
               .eq(Task::getWorkflowInstanceId, workflowInstanceId)
               .orderByAsc(Task::getCreateTime);
        return list(wrapper);
    }

    @Override
    public List<Task> getTasksByAssignee(String assigneeId) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0)
               .eq(Task::getAssigneeId, assigneeId)
               .orderByDesc(Task::getPriority)
               .orderByDesc(Task::getCreateTime);
        return list(wrapper);
    }

    @Override
    public List<Task> getTasksByExecutor(String executorId) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0)
               .eq(Task::getExecutorId, executorId)
               .orderByDesc(Task::getActualStartTime);
        return list(wrapper);
    }

    @Override
    public List<Task> getPendingTasks(String assigneeId) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0)
               .eq(Task::getAssigneeId, assigneeId)
               .eq(Task::getStatus, Task.STATUS_PENDING)
               .orderByDesc(Task::getPriority)
               .orderByAsc(Task::getCreateTime);
        return list(wrapper);
    }

    @Override
    public List<Task> getRunningTasks(String executorId) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0)
               .eq(Task::getExecutorId, executorId)
               .eq(Task::getStatus, Task.STATUS_RUNNING)
               .orderByAsc(Task::getActualStartTime);
        return list(wrapper);
    }

    @Override
    public List<Task> getTimeoutTasks() {
        // 这里应该使用自定义SQL查询超时任务
        // 暂时返回空列表
        return baseMapper.selectTimeoutTasks();
    }

    @Override
    public boolean updateTaskProgress(String taskId, int progress, String executionLog) {
        try {
            Task task = new Task();
            task.setId(taskId);
            task.updateProgress(progress);
            task.setExecutionLog(executionLog);
            task.setUpdateTime(LocalDateTime.now());
            return updateById(task);
        } catch (Exception e) {
            log.error("更新任务进度失败", e);
            return false;
        }
    }

    @Override
    public int batchAssignTasks(List<String> taskIds, String assigneeId, String assigneeName) {
        int successCount = 0;
        for (String taskId : taskIds) {
            if (assignTask(taskId, assigneeId, assigneeName)) {
                successCount++;
            }
        }
        return successCount;
    }

    @Override
    public int batchCancelTasks(List<String> taskIds, String reason) {
        int successCount = 0;
        for (String taskId : taskIds) {
            if (cancelTask(taskId, reason)) {
                successCount++;
            }
        }
        return successCount;
    }

    @Override
    public Map<String, Object> getTaskStatistics(String assigneeId) {
        Map<String, Object> statistics = new HashMap<>();
        
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0);
        if (StringUtils.hasText(assigneeId)) {
            wrapper.eq(Task::getAssigneeId, assigneeId);
        }
        
        long totalCount = count(wrapper);
        
        // 统计各状态任务数量
        for (String status : new String[]{Task.STATUS_PENDING, Task.STATUS_RUNNING, Task.STATUS_COMPLETED, Task.STATUS_FAILED, Task.STATUS_CANCELLED}) {
            wrapper.clear();
            wrapper.eq(Task::getDeleted, 0).eq(Task::getStatus, status);
            if (StringUtils.hasText(assigneeId)) {
                wrapper.eq(Task::getAssigneeId, assigneeId);
            }
            long statusCount = count(wrapper);
            statistics.put(status.toLowerCase() + "Count", statusCount);
        }
        
        statistics.put("totalCount", totalCount);
        return statistics;
    }

    @Override
    public Map<String, Object> getTaskExecutionReport(LocalDateTime startTime, LocalDateTime endTime) {
        Map<String, Object> report = new HashMap<>();
        
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0);
        if (startTime != null) {
            wrapper.ge(Task::getCreateTime, startTime);
        }
        if (endTime != null) {
            wrapper.le(Task::getCreateTime, endTime);
        }
        
        List<Task> tasks = list(wrapper);
        
        long totalTasks = tasks.size();
        long completedTasks = tasks.stream().mapToLong(t -> Task.STATUS_COMPLETED.equals(t.getStatus()) ? 1 : 0).sum();
        long failedTasks = tasks.stream().mapToLong(t -> Task.STATUS_FAILED.equals(t.getStatus()) ? 1 : 0).sum();
        
        report.put("totalTasks", totalTasks);
        report.put("completedTasks", completedTasks);
        report.put("failedTasks", failedTasks);
        report.put("successRate", totalTasks > 0 ? (double) completedTasks / totalTasks * 100 : 0);
        
        return report;
    }

    @Override
    public int handleTimeoutTasks() {
        List<Task> timeoutTasks = getTimeoutTasks();
        int handledCount = 0;
        
        for (Task task : timeoutTasks) {
            try {
                task.setStatus(Task.STATUS_TIMEOUT);
                task.setActualEndTime(LocalDateTime.now());
                task.setErrorMessage("任务执行超时");
                task.setUpdateTime(LocalDateTime.now());
                
                if (updateById(task)) {
                    handledCount++;
                }
            } catch (Exception e) {
                log.error("处理超时任务失败: {}", task.getId(), e);
            }
        }
        
        return handledCount;
    }

    @Override
    public int autoRetryFailedTasks() {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0)
               .eq(Task::getStatus, Task.STATUS_FAILED);
        
        List<Task> failedTasks = list(wrapper);
        int retriedCount = 0;
        
        for (Task task : failedTasks) {
            if (task.canRetry()) {
                if (retryTask(task.getId())) {
                    retriedCount++;
                }
            }
        }
        
        return retriedCount;
    }

    @Override
    public int cleanupCompletedTasks(int daysToKeep) {
        LocalDateTime cutoffTime = LocalDateTime.now().minusDays(daysToKeep);
        
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Task::getStatus, Task.STATUS_COMPLETED, Task.STATUS_CANCELLED)
               .lt(Task::getActualEndTime, cutoffTime);
        
        List<Task> tasksToCleanup = list(wrapper);
        int cleanedCount = 0;
        
        for (Task task : tasksToCleanup) {
            task.setDeleted(1);
            task.setUpdateTime(LocalDateTime.now());
            if (updateById(task)) {
                cleanedCount++;
            }
        }
        
        return cleanedCount;
    }

    @Override
    public List<Task> exportTasks(LocalDateTime startTime, LocalDateTime endTime, String status) {
        LambdaQueryWrapper<Task> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Task::getDeleted, 0);
        
        if (startTime != null) {
            wrapper.ge(Task::getCreateTime, startTime);
        }
        if (endTime != null) {
            wrapper.le(Task::getCreateTime, endTime);
        }
        if (StringUtils.hasText(status)) {
            wrapper.eq(Task::getStatus, status);
        }
        
        wrapper.orderByDesc(Task::getCreateTime);
        return list(wrapper);
    }

    @Override
    public Map<String, Object> getTaskDependencies(String taskId) {
        Map<String, Object> dependencies = new HashMap<>();
        
        // 查找子任务
        LambdaQueryWrapper<Task> childWrapper = new LambdaQueryWrapper<>();
        childWrapper.eq(Task::getDeleted, 0)
                   .eq(Task::getParentTaskId, taskId);
        List<Task> childTasks = list(childWrapper);
        
        // 查找父任务
        Task task = getById(taskId);
        Task parentTask = null;
        if (task != null && StringUtils.hasText(task.getParentTaskId())) {
            parentTask = getById(task.getParentTaskId());
        }
        
        dependencies.put("childTasks", childTasks);
        dependencies.put("parentTask", parentTask);
        dependencies.put("hasChildren", !childTasks.isEmpty());
        dependencies.put("hasParent", parentTask != null);
        
        return dependencies;
    }

    @Override
    public Map<String, Object> checkTaskExecutable(String taskId) {
        Map<String, Object> result = new HashMap<>();
        
        Task task = getById(taskId);
        if (task == null) {
            result.put("executable", false);
            result.put("reason", "任务不存在");
            return result;
        }
        
        if (!Task.STATUS_PENDING.equals(task.getStatus())) {
            result.put("executable", false);
            result.put("reason", "任务状态不是待处理状态");
            return result;
        }
        
        if (!StringUtils.hasText(task.getAssigneeId())) {
            result.put("executable", false);
            result.put("reason", "任务未分配执行人");
            return result;
        }
        
        // 检查父任务是否完成
        if (StringUtils.hasText(task.getParentTaskId())) {
            Task parentTask = getById(task.getParentTaskId());
            if (parentTask != null && !Task.STATUS_COMPLETED.equals(parentTask.getStatus())) {
                result.put("executable", false);
                result.put("reason", "父任务尚未完成");
                return result;
            }
        }
        
        result.put("executable", true);
        result.put("reason", "任务可以执行");
        return result;
    }
}
