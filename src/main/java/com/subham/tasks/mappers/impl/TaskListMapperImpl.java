package com.subham.tasks.mappers.impl;

import com.subham.tasks.domain.entities.Task;
import com.subham.tasks.domain.entities.TaskList;
import com.subham.tasks.domain.entities.TaskStatus;
import com.subham.tasks.domain.entities.dto.TaskListDto;
import com.subham.tasks.mappers.TaskListMapper;
import com.subham.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {
    
    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::fromDto)
                                .toList()
                        ).orElse(null),
                null,
                null
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {

        return new TaskListDto( // create an instance of TaskListDto and copy the value inside it
                taskList.getId(), // take ID from the input object
                taskList.getTitle(), // take Title
                taskList.getDescription(), // take description
                Optional.ofNullable(taskList.getTasks())// if the value if not null wrap it else optional.empty (used to handle NullPointerException)
                        .map(List::size)
                        .orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks ->
                                tasks.stream().map(taskMapper::toDto).toList()
                        ).orElse(null)
        );

    }


    private Double calculateTaskListProgress(List<Task> tasks){
        if(null == tasks){
            return null;
        }
        long closedTaskCount = tasks.stream().filter(task ->
                TaskStatus.CLOSED == task.getStatus()
        ).count();

        return (double) closedTaskCount / tasks.size();
    }

}

