package com.subham.tasks.domain.entities.dto;

import com.subham.tasks.domain.entities.TaskPriority;
import com.subham.tasks.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {

}
