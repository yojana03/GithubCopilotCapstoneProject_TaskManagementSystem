package com.example.taskmanager.service;

import com.example.taskmanager.api.dto.CreateTaskRequest;
import com.example.taskmanager.api.dto.TaskResponse;
import com.example.taskmanager.api.dto.UpdateTaskRequest;
import com.example.taskmanager.domain.Priority;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponse create(CreateTaskRequest request) {
        Task task = new Task(request.getTitle(), request.getStatus(), request.getPriority());
        return TaskResponse.from(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAll() {
        return taskRepository.findAllByOrderByIdAsc().stream()
                .map(TaskResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getByPriority(Priority priority) {
        return taskRepository.findAllByPriorityOrderByIdAsc(priority).stream()
                .map(TaskResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse getById(Long id) {
        return TaskResponse.from(findTask(id));
    }

    public TaskResponse update(Long id, UpdateTaskRequest request) {
        Task task = findTask(id);

        if (request.getTitle() != null) {
            if (request.getTitle().isBlank() || request.getTitle().length() > 255) {
                throw new BadRequestException("Task title must be non-blank and at most 255 characters.");
            }
            task.setTitle(request.getTitle());
        }
        if (request.getStatus() != null) {
            if (request.getStatus().isBlank() || request.getStatus().length() > 32) {
                throw new BadRequestException("Task status must be non-blank and at most 32 characters.");
            }
            task.setStatus(request.getStatus());
        }
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }

        return TaskResponse.from(taskRepository.save(task));
    }

    public void delete(Long id) {
        taskRepository.delete(findTask(id));
    }

    private Task findTask(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
