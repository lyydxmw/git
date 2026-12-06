package com.example.taskapi.task;

import com.example.taskapi.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Task REST 接口（第 2 周任务 2：OpenAPI 注解文档）
 *
 * Swagger UI 地址：http://localhost:8080/swagger-ui.html
 */
@Tag(name = "Task 接口", description = "任务的增删改查")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @Operation(summary = "新增任务")
    @PostMapping
    public ApiResponse<Task> create(@Valid @RequestBody TaskRequest request) {
        return ApiResponse.success(taskService.create(request));
    }

    @Operation(summary = "查询单个任务")
    @GetMapping("/{id}")
    public ApiResponse<Task> getById(@PathVariable Long id) {
        return ApiResponse.success(taskService.getById(id));
    }

    @Operation(summary = "查询全部任务")
    @GetMapping
    public ApiResponse<List<Task>> list() {
        return ApiResponse.success(taskService.list());
    }

    @Operation(summary = "修改任务")
    @PutMapping("/{id}")
    public ApiResponse<Task> update(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
        return ApiResponse.success(taskService.update(id, request));
    }

    @Operation(summary = "删除任务")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        taskService.delete(id);
        return ApiResponse.success();
    }
}
