package com.example.taskapi.common;

/**
 * 业务异常（第 2 周任务 1）
 *
 * 业务代码里遇到"数据不存在""状态不允许"等情况时抛出，
 * 由 GlobalExceptionHandler 统一转换为错误响应。
 */
public class BusinessException extends RuntimeException {

    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    /** 快捷方式：资源不存在 */
    public static BusinessException notFound(String message) {
        return new BusinessException(404, message);
    }

    public int getCode() {
        return code;
    }
}
