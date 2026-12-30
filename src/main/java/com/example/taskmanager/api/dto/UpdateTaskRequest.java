package com.example.taskmanager.api.dto;

import com.example.taskmanager.domain.Priority;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;

public class UpdateTaskRequest {
    private String title;
    private String status;
    private Priority priority;

    public String getTitle() {
        return title;
    }

    @JsonSetter(value = "title", nulls = Nulls.FAIL)
    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    @JsonSetter(value = "status", nulls = Nulls.FAIL)
    public void setStatus(String status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    @JsonSetter(value = "priority", nulls = Nulls.FAIL)
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
