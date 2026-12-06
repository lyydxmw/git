package com.example.taskapi.task;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 任务新增/修改请求 DTO（第 2 周任务 2：Bean Validation 校验）
 */
@Schema(description = "任务新增/修改请求")
public class TaskRequest {

    @Schema(description = "任务标题", example = "学习 Spring Boot 异常处理", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "标题不能为空")
    @Size(max = 50, message = "标题不能超过 50 个字符")
    private String title;

    @Schema(description = "任务描述", example = "看 P46-P47 并完成编码练习")
    @Size(max = 200, message = "描述不能超过 200 个字符")
    private String description;

    @Schema(description = "是否已完成", example = "false")
    private boolean done;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
