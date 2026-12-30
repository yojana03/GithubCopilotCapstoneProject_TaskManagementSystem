package com.example.taskmanager.service;

import com.example.taskmanager.api.dto.CreateTaskRequest;
import com.example.taskmanager.api.dto.TaskResponse;
import com.example.taskmanager.api.dto.UpdateTaskRequest;
import com.example.taskmanager.domain.Priority;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createDefaultsPriorityToMedium() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Fix login issue");
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskResponse response = taskService.create(request);

        assertThat(response.priority()).isEqualTo(Priority.MEDIUM);
        assertThat(response.status()).isEqualTo("PENDING");
    }

    @Test
    void updateWithoutPriorityPreservesExistingPriority() {
        Task task = new Task("Old title", "PENDING", Priority.HIGH);
        ReflectionTestUtils.setField(task, "id", 1L);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);
        UpdateTaskRequest request = new UpdateTaskRequest();
        request.setTitle("New title");

        TaskResponse response = taskService.update(1L, request);

        assertThat(response.title()).isEqualTo("New title");
        assertThat(response.priority()).isEqualTo(Priority.HIGH);
    }

    @Test
    void filterDelegatesExactPriorityToRepository() {
        taskService.getByPriority(Priority.LOW);

        verify(taskRepository).findAllByPriorityOrderByIdAsc(Priority.LOW);
    }
}
