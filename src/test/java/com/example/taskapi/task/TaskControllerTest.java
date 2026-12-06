package com.example.taskapi.task;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * 第 2 周任务 3：JUnit 5 + MockMvc 基础测试
 *
 * 覆盖三类场景：正常请求、参数错误、数据不存在（共 7 个测试）。
 */
@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /** 测试辅助：新增一个任务，返回其 id */
    private long createTask(String title) throws Exception {
        String body = mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"" + title + "\",\"description\":\"测试任务\"}"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString(java.nio.charset.StandardCharsets.UTF_8);
        // 从统一响应 JSON 中解析 id，避免依赖第三方 JSON 库
        int idx = body.indexOf("\"id\":");
        return Long.parseLong(body.substring(idx + 5, body.indexOf(",", idx)));
    }

    @Test
    @DisplayName("正常请求：新增任务成功，返回统一响应结构")
    void createTask_success() throws Exception {
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"学习异常处理\",\"description\":\"P46-P47\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.message").value("success"))
                .andExpect(jsonPath("$.data.id").isNumber())
                .andExpect(jsonPath("$.data.title").value("学习异常处理"));
    }

    @Test
    @DisplayName("正常请求：查询全部任务返回列表")
    void listTasks_success() throws Exception {
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("正常请求：修改任务成功")
    void updateTask_success() throws Exception {
        long id = createTask("旧标题");
        mockMvc.perform(put("/api/tasks/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"新标题\",\"done\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data.title").value("新标题"))
                .andExpect(jsonPath("$.data.done").value(true));
    }

    @Test
    @DisplayName("正常请求：删除任务成功")
    void deleteTask_success() throws Exception {
        long id = createTask("待删除");
        mockMvc.perform(delete("/api/tasks/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0));
        // 删除后再次查询应报不存在
        mockMvc.perform(get("/api/tasks/" + id))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("参数错误：标题为空时新增失败，返回 400")
    void createTask_blankTitle() throws Exception {
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("标题不能为空")));
    }

    @Test
    @DisplayName("参数错误：标题超过 50 字符时新增失败")
    void createTask_titleTooLong() throws Exception {
        String longTitle = "x".repeat(51);
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"" + longTitle + "\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("标题不能超过 50 个字符")));
    }

    @Test
    @DisplayName("数据不存在：查询不存在的任务，返回 404 业务错误码")
    void getTask_notFound() throws Exception {
        mockMvc.perform(get("/api/tasks/99999"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("任务不存在")));
    }
}
