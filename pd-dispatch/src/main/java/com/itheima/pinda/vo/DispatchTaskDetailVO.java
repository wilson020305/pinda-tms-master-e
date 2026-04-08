package com.itheima.pinda.vo;

import com.itheima.pinda.enums.PriorityLevel;
import com.itheima.pinda.enums.TaskStatus;
import com.itheima.pinda.enums.TaskType;

import java.time.LocalDateTime;
import java.util.List;

public class DispatchTaskDetailVO {

    private Long taskId;
    private String taskName;
    private TaskType taskType;
    private TaskStatus status;
    private String description;
    private String algorithmType;
    private PriorityLevel priorityLevel;
    private List<Long> orderIds;
    private List<Long> vehicleIds;
    private List<Long> driverIds;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private DispatchResultVO result;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskType taskType) {
        this.taskType = taskType;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAlgorithmType() {
        return algorithmType;
    }

    public void setAlgorithmType(String algorithmType) {
        this.algorithmType = algorithmType;
    }

    public PriorityLevel getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(PriorityLevel priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public List<Long> getOrderIds() {
        return orderIds;
    }

    public void setOrderIds(List<Long> orderIds) {
        this.orderIds = orderIds;
    }

    public List<Long> getVehicleIds() {
        return vehicleIds;
    }

    public void setVehicleIds(List<Long> vehicleIds) {
        this.vehicleIds = vehicleIds;
    }

    public List<Long> getDriverIds() {
        return driverIds;
    }

    public void setDriverIds(List<Long> driverIds) {
        this.driverIds = driverIds;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public DispatchResultVO getResult() {
        return result;
    }

    public void setResult(DispatchResultVO result) {
        this.result = result;
    }
}
