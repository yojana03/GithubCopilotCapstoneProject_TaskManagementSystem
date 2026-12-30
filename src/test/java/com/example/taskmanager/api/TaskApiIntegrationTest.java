package com.example.taskmanager.api;

import com.example.taskmanager.domain.Priority;
import com.example.taskmanager.repository.TaskRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TaskApiIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void clearTasks() {
        taskRepository.deleteAll();
    }

    @Test
    void createDefaultsPriorityAndReturnsTaskFields() throws Exception {
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Fix login issue"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Fix login issue"))
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.priority").value("MEDIUM"));
    }

    @Test
    void createAcceptsEachAllowedPriority() throws Exception {
        for (Priority priority : Priority.values()) {
            mockMvc.perform(post("/api/tasks")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                    {"title":"Task","priority":"%s"}
                                    """.formatted(priority)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.priority").value(priority.name()));
        }
    }

    @Test
    void createRejectsInvalidLowercaseAndExplicitNullPriority() throws Exception {
        for (String priority : new String[] {"high", "URGENT", ""}) {
            mockMvc.perform(post("/api/tasks")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                    {"title":"Task","priority":"%s"}
                                    """.formatted(priority)))
                    .andExpect(status().isBadRequest());
        }
        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Task","priority":null}
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateWithoutPriorityPreservesItAndAllReadResponsesIncludePriority() throws Exception {
        long id = createTask("Fix login issue", "HIGH");

        mockMvc.perform(put("/api/tasks/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"Fix authentication"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priority").value("HIGH"));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].priority").value("HIGH"));

        mockMvc.perform(get("/api/tasks/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priority").value("HIGH"));
    }

    @Test
    void updatePriorityAndFilterTasksWithoutChangingListOrder() throws Exception {
        long first = createTask("First", "HIGH");
        long second = createTask("Second", "LOW");

        mockMvc.perform(get("/api/tasks").param("priority", "HIGH"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value((int) first));

        mockMvc.perform(put("/api/tasks/{id}", first)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"priority":"MEDIUM"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priority").value("MEDIUM"));

        mockMvc.perform(get("/api/tasks").param("priority", "MEDIUM"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value((int) first))
                .andExpect(jsonPath("$[0].priority").value("MEDIUM"));

        mockMvc.perform(get("/api/tasks").param("priority", "LOW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value((int) second));
    }

    @Test
    void invalidPriorityQueryAndExplicitNullOnUpdateReturnBadRequest() throws Exception {
        long id = createTask("Task", "HIGH");

        for (String priority : new String[] {"high", "URGENT", ""}) {
            mockMvc.perform(get("/api/tasks").param("priority", priority))
                    .andExpect(status().isBadRequest());
            mockMvc.perform(put("/api/tasks/{id}", id)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("""
                                    {"priority":"%s"}
                                    """.formatted(priority)))
                    .andExpect(status().isBadRequest());
        }

        mockMvc.perform(put("/api/tasks/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"priority":null}
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void missingTaskReturnsNotFoundAndDeleteReturnsNoContent() throws Exception {
        mockMvc.perform(get("/api/tasks/{id}", 999L))
                .andExpect(status().isNotFound());

        long id = createTask("Task", "LOW");
        mockMvc.perform(delete("/api/tasks/{id}", id))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/api/tasks/{id}", id))
                .andExpect(status().isNotFound());
    }

    private long createTask(String title, String priority) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title":"%s","priority":"%s"}
                                """.formatted(title, priority)))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asLong();
    }
}
