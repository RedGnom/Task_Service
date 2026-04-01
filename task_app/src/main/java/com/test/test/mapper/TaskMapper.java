package com.test.test.mapper;

import com.test.test.dto.RequestTaskDto;
import com.test.test.dto.TaskDto;
import com.test.test.entity.Task;
import com.test.test.enums.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public Task createTask(RequestTaskDto request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus() != null ? request.getStatus(): TaskStatus.PENDING);
        return task;
    }

    public void updateTask(RequestTaskDto request, Task task){
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

    }

    public TaskDto toTaskDto(Task task) {
        return new TaskDto(task);
    }
}
