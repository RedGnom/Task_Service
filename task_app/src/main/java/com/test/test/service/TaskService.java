package com.test.test.service;

import com.test.test.dto.RequestTaskDto;
import com.test.test.dto.TaskDto;
import com.test.test.entity.Task;
import com.test.test.enums.TaskStatus;
import com.test.test.exception.TaskNotFoundException;
import com.test.test.mapper.TaskMapper;
import com.test.test.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    public TaskService(TaskRepository repository, TaskMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<TaskDto> findByStatus(TaskStatus status){
        List<Task> tasks;
        if(status == null){
            tasks = repository.findAll();
        }
        else{
            tasks = repository.findByStatus(status);
        }


        return tasks.stream().map(mapper::toTaskDto)
                .collect(Collectors.toList());
    }

    public TaskDto findTaskById(Long id){
        Task task = getTaskById(id);
        return mapper.toTaskDto(task);
    }

    private Task getTaskById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public TaskDto createTask(RequestTaskDto request){
        Task task = mapper.createTask(request);
        return mapper.toTaskDto(repository.save(task));
    }

    public TaskDto updateTask(Long id, RequestTaskDto request){
        Task task = getTaskById(id);

        mapper.updateTask(request, task);

        return mapper.toTaskDto(repository.save(task));
    }

    public void deleteTask(Long id) {
        if (!repository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public TaskDto updateTaskStatus(Long id, TaskStatus status){
        Task task = getTaskById(id);
        task.setStatus(status);

        return mapper.toTaskDto(repository.save(task));
    }






}
