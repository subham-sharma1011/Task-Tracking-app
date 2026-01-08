package com.subham.tasks.mappers;

import com.subham.tasks.domain.entities.TaskList;
import com.subham.tasks.domain.entities.dto.TaskListDto;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
}
