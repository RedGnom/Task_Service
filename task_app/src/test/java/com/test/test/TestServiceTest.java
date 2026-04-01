package com.test.test;

import com.test.test.dto.TaskDto;
import com.test.test.entity.Task;
import com.test.test.exception.TaskNotFoundException;
import com.test.test.mapper.TaskMapper;
import com.test.test.repository.TaskRepository;
import com.test.test.service.TaskService;
import org.assertj.core.api.Assert;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestServiceTest {
    @Mock
    private TaskRepository repository;

    @Mock
    private TaskMapper mapper;

    @InjectMocks
    private TaskService service;


    @Test
    void findTaskById_whenExist_returnDto(){
        Long id = 1L;
        String title = "Test";
        Task task = new Task();
        task.setId(id);
        task.setTitle(title);

        TaskDto dto = new TaskDto();
        dto.setId(id);
        dto.setTitle(title);

        when(repository.findById(id)).thenReturn(Optional.of(task));
        when(mapper.toTaskDto(task)).thenReturn(dto);

        TaskDto result = service.findTaskById(id);

        assertNotNull(result);
        assertEquals(id, dto.getId());
        assertEquals(title, dto.getTitle());
    }

    @Test
    void findTaskById_whenNotExist_returnExeption(){
        Long id = 999L;
        Task task = new Task();
        task.setId(id);

        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.findTaskById(id));
        verify(repository).findById(id);
    }
}
