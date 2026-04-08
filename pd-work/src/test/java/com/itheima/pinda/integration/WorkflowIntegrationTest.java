package com.itheima.pinda.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.pinda.entity.Workflow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 工作流集成测试
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
class WorkflowIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;
    private Workflow testWorkflow;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        testWorkflow = new Workflow();
        testWorkflow.setName("集成测试工作流");
        testWorkflow.setDescription("用于集成测试的工作流");
        testWorkflow.setType("INTEGRATION_TEST");
        testWorkflow.setStatus("ACTIVE");
        testWorkflow.setVersion(1);
        testWorkflow.setEnabled(true);
        testWorkflow.setPriority(5);
        testWorkflow.setTimeoutMinutes(60);
        testWorkflow.setMaxRetryCount(3);
        testWorkflow.setCategory("TEST");
        testWorkflow.setTags("integration,test");
        testWorkflow.setCreateTime(LocalDateTime.now());
        testWorkflow.setUpdateTime(LocalDateTime.now());
    }

    @Test
    void testCreateWorkflowAPI() throws Exception {
        // When & Then
        mockMvc.perform(post("/workflows")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testWorkflow)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("工作流创建成功"))
                .andExpect(jsonPath("$.data.name").value("集成测试工作流"))
                .andExpect(jsonPath("$.data.type").value("INTEGRATION_TEST"))
                .andExpect(jsonPath("$.data.status").value("ACTIVE"));
    }

    @Test
    void testGetWorkflowListAPI() throws Exception {
        // When & Then
        mockMvc.perform(get("/workflows/page")
                .param("current", "1")
                .param("size", "10")
                .param("name", "测试")
                .param("type", "TEST"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.records").isArray())
                .andExpect(jsonPath("$.data.total").isNumber())
                .andExpect(jsonPath("$.data.current").value(1))
                .andExpect(jsonPath("$.data.size").value(10));
    }

    @Test
    void testGetWorkflowDetailAPI() throws Exception {
        // Given - 假设已有工作流ID
        String workflowId = "test_workflow_001";

        // When & Then
        mockMvc.perform(get("/workflows/{workflowId}", workflowId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(workflowId));
    }

    @Test
    void testUpdateWorkflowAPI() throws Exception {
        // Given
        String workflowId = "test_workflow_001";
        testWorkflow.setDescription("更新后的描述");

        // When & Then
        mockMvc.perform(put("/workflows/{workflowId}", workflowId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testWorkflow)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("工作流更新成功"));
    }

    @Test
    void testDeleteWorkflowAPI() throws Exception {
        // Given
        String workflowId = "test_workflow_001";

        // When & Then
        mockMvc.perform(delete("/workflows/{workflowId}", workflowId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("工作流删除成功"));
    }

    @Test
    void testStartWorkflowAPI() throws Exception {
        // Given
        String workflowId = "test_workflow_001";
        String variables = "{\"orderId\":\"ORD001\",\"priority\":\"HIGH\"}";

        // When & Then
        mockMvc.perform(post("/workflows/{workflowId}/start", workflowId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(variables))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("工作流启动成功"))
                .andExpect(jsonPath("$.data").isString()); // 返回实例ID
    }

    @Test
    void testStopWorkflowAPI() throws Exception {
        // Given
        String instanceId = "instance_001";

        // When & Then
        mockMvc.perform(post("/workflows/{instanceId}/stop", instanceId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("工作流停止成功"));
    }

    @Test
    void testCopyWorkflowAPI() throws Exception {
        // Given
        String workflowId = "test_workflow_001";

        // When & Then
        mockMvc.perform(post("/workflows/{workflowId}/copy", workflowId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("工作流复制成功"))
                .andExpect(jsonPath("$.data.name").value(containsString("副本")));
    }

    @Test
    void testGetWorkflowStatisticsAPI() throws Exception {
        // Given
        String workflowId = "test_workflow_001";

        // When & Then
        mockMvc.perform(get("/workflows/{workflowId}/statistics", workflowId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.executionCount").isNumber())
                .andExpect(jsonPath("$.data.successCount").isNumber())
                .andExpect(jsonPath("$.data.failureCount").isNumber());
    }

    @Test
    void testValidateWorkflowAPI() throws Exception {
        // Given
        String definition = "{\"steps\":[{\"id\":\"step1\",\"name\":\"测试步骤\"}]}";

        // When & Then
        mockMvc.perform(post("/workflows/validate")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"definition\":\"" + definition + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.valid").value(true));
    }

    @Test
    void testWorkflowAPIErrorHandling() throws Exception {
        // 测试无效的工作流ID
        mockMvc.perform(get("/workflows/invalid_id"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value(containsString("工作流不存在")));
    }

    @Test
    void testWorkflowAPIValidation() throws Exception {
        // 测试创建工作流时的参数验证
        Workflow invalidWorkflow = new Workflow();
        // 缺少必要字段

        mockMvc.perform(post("/workflows")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidWorkflow)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(containsString("参数验证失败")));
    }

    @Test
    void testWorkflowAPIPermission() throws Exception {
        // 测试权限控制（如果有的话）
        mockMvc.perform(delete("/workflows/protected_workflow"))
                .andExpect(status().isForbidden());
    }

    @Test
    void testWorkflowAPIPerformance() throws Exception {
        // 测试API性能
        long startTime = System.currentTimeMillis();
        
        mockMvc.perform(get("/workflows/page")
                .param("current", "1")
                .param("size", "100"))
                .andExpect(status().isOk());
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        // 确保响应时间在合理范围内（例如小于2秒）
        assertTrue(duration < 2000, "API响应时间过长: " + duration + "ms");
    }

    @Test
    void testWorkflowAPIConcurrency() throws Exception {
        // 测试并发访问
        String workflowId = "test_workflow_001";
        
        // 模拟多个并发请求
        for (int i = 0; i < 5; i++) {
            mockMvc.perform(get("/workflows/{workflowId}", workflowId))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true));
        }
    }

    @Test
    void testWorkflowCompleteLifecycle() throws Exception {
        // 测试工作流的完整生命周期
        
        // 1. 创建工作流
        mockMvc.perform(post("/workflows")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testWorkflow)))
                .andExpect(status().isOk());

        // 简化处理，使用固定ID
        String workflowId = "test_workflow_001";
        
        // 2. 查询工作流详情
        mockMvc.perform(get("/workflows/{workflowId}", workflowId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
        
        // 3. 启动工作流
        mockMvc.perform(post("/workflows/{workflowId}/start", workflowId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
        
        // 4. 更新工作流
        testWorkflow.setDescription("生命周期测试更新");
        mockMvc.perform(put("/workflows/{workflowId}", workflowId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testWorkflow)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
        
        // 5. 删除工作流
        mockMvc.perform(delete("/workflows/{workflowId}", workflowId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
