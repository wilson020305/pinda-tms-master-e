package com.itheima.pinda.common.utils;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 统一返回结果类
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Data
@ApiModel(value = "Result", description = "统一返回结果")
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 成功状态码
     */
    public static final int SUCCESS_CODE = 200;

    /**
     * 失败状态码
     */
    public static final int ERROR_CODE = 500;

    /**
     * 状态码
     */
    @ApiModelProperty("状态码")
    private int code;

    /**
     * 返回消息
     */
    @ApiModelProperty("返回消息")
    private String message;

    /**
     * 返回数据
     */
    @ApiModelProperty("返回数据")
    private T data;

    /**
     * 是否成功
     */
    @ApiModelProperty("是否成功")
    private boolean success;

    /**
     * 时间戳
     */
    @ApiModelProperty("时间戳")
    private long timestamp;

    public Result() {
        this.timestamp = System.currentTimeMillis();
    }

    public Result(int code, String message, T data, boolean success) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.success = success;
        this.timestamp = System.currentTimeMillis();
    }

    /**
     * 成功返回结果
     */
    public static <T> Result<T> success() {
        return new Result<>(SUCCESS_CODE, "操作成功", null, true);
    }

    /**
     * 成功返回结果
     * @param data 返回数据
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(SUCCESS_CODE, "操作成功", data, true);
    }

    /**
     * 成功返回结果
     * @param message 返回消息
     */
    public static <T> Result<T> success(String message) {
        return new Result<>(SUCCESS_CODE, message, null, true);
    }

    /**
     * 成功返回结果
     * @param message 返回消息
     * @param data 返回数据
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(SUCCESS_CODE, message, data, true);
    }

    /**
     * 失败返回结果
     */
    public static <T> Result<T> error() {
        return new Result<>(ERROR_CODE, "操作失败", null, false);
    }

    /**
     * 失败返回结果
     * @param message 错误消息
     */
    public static <T> Result<T> error(String message) {
        return new Result<>(ERROR_CODE, message, null, false);
    }

    /**
     * 失败返回结果
     * @param code 错误码
     * @param message 错误消息
     */
    public static <T> Result<T> error(int code, String message) {
        return new Result<>(code, message, null, false);
    }

    /**
     * 失败返回结果
     * @param code 错误码
     * @param message 错误消息
     * @param data 返回数据
     */
    public static <T> Result<T> error(int code, String message, T data) {
        return new Result<>(code, message, data, false);
    }

    /**
     * 根据条件返回成功或失败
     * @param condition 条件
     * @param successMessage 成功消息
     * @param errorMessage 失败消息
     */
    public static <T> Result<T> condition(boolean condition, String successMessage, String errorMessage) {
        return condition ? success(successMessage) : error(errorMessage);
    }

    /**
     * 根据条件返回成功或失败
     * @param condition 条件
     * @param successMessage 成功消息
     * @param successData 成功数据
     * @param errorMessage 失败消息
     */
    public static <T> Result<T> condition(boolean condition, String successMessage, T successData, String errorMessage) {
        return condition ? success(successMessage, successData) : error(errorMessage);
    }
}
