package com.itheima.pinda.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.pinda.DispatchApplication;
import com.itheima.pinda.DTO.DispatchTaskCreateDTO;
import com.itheima.pinda.enums.TaskType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest(classes = DispatchApplication.class)
@AutoConfigureMockMvc
public class DispatchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetDispatchTaskPage() throws Exception {
        mockMvc.perform(get("/dispatch/task/page")
                .param("current", "1")
                .param("size", "10")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0));
    }

    @Test
    public void testCreateDispatchTask() throws Exception {
        DispatchTaskCreateDTO dto = new DispatchTaskCreateDTO();
        dto.setTaskName("Test Task");
        dto.setTaskType(TaskType.DAILY);
        dto.setOrderIds(Collections.singletonList(1L));
        
        mockMvc.perform(post("/dispatch/task")
                .content(objectMapper.writeValueAsString(dto))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0));
    }
}
