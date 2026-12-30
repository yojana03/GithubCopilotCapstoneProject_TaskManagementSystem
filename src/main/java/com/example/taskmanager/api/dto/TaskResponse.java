package com.example.taskmanager.api.dto;

import com.example.taskmanager.domain.Priority;
import com.example.taskmanager.domain.Task;

public record TaskResponse(Long id, String title, String status, Priority priority) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getStatus(), task.getPriority());
    }
}
