package com.test.test.dto;

import com.test.test.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RequestTaskDto {

    @NotBlank
    private String title;
    private String description;
    private TaskStatus status;
}
