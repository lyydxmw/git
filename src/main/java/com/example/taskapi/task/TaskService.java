package com.example.taskapi.task;

import com.example.taskapi.common.BusinessException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 任务业务逻辑（内存版 Map 存储）
 *
 * 第 1 周已实现的分层结构：Controller 只做参数接收，
 * 业务逻辑和数据存储都在 Service。
 */
@Service
public class TaskService {

    private final Map<Long, Task> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    /** 新增任务 */
    public Task create(TaskRequest request) {
        Task task = new Task();
        task.setId(idGenerator.incrementAndGet());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDone(request.isDone());
        task.setCreatedAt(LocalDateTime.now());
        store.put(task.getId(), task);
        return task;
    }

    /** 查询单个任务；不存在时抛业务异常 */
    public Task getById(Long id) {
        Task task = store.get(id);
        if (task == null) {
            throw BusinessException.notFound("任务不存在, id=" + id);
        }
        return task;
    }

    /** 查询全部任务 */
    public List<Task> list() {
        return new ArrayList<>(store.values());
    }

    /** 修改任务；不存在时抛业务异常 */
    public Task update(Long id, TaskRequest request) {
        Task task = getById(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDone(request.isDone());
        return task;
    }

    /** 删除任务；不存在时抛业务异常 */
    public void delete(Long id) {
        if (store.remove(id) == null) {
            throw BusinessException.notFound("任务不存在, id=" + id);
        }
    }
}
