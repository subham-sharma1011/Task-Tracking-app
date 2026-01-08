package com.subham.tasks.mappers;

import com.subham.tasks.domain.entities.Task;
import com.subham.tasks.domain.entities.dto.TaskDto;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto); // takes a taskdto and return Task
    TaskDto toDto(Task task); // Take Task ad return taskDto
}
