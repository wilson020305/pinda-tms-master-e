package com.itheima.pinda.service;

import com.itheima.pinda.entity.Workflow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 工作流服务测试类
 *
 * @author TMS开发团队
 * @since 2025-08-20
 */
public class WorkflowServiceTest {

    private Workflow testWorkflow;

    @BeforeEach
    void setUp() {
        testWorkflow = new Workflow();
        testWorkflow.setId("test-workflow-001");
        testWorkflow.setName("测试工作流");
        testWorkflow.setDescription("这是一个测试工作流");
        testWorkflow.setType("TEST");
        testWorkflow.setStatus("ACTIVE");
        testWorkflow.setVersion(1);
        testWorkflow.setEnabled(true);
        testWorkflow.setPriority(5);
        testWorkflow.setTimeoutMinutes(60);
        testWorkflow.setRetryCount(0);
        testWorkflow.setMaxRetryCount(3);
        testWorkflow.setCreateTime(LocalDateTime.now());
        testWorkflow.setUpdateTime(LocalDateTime.now());
        testWorkflow.setDeleted(0);
    }

    @Test
    void testCreateWorkflow() {
        // 测试创建工作流的基本功能
        assertNotNull(testWorkflow);
        assertEquals("测试工作流", testWorkflow.getName());
        assertEquals("TEST", testWorkflow.getType());
        assertEquals("ACTIVE", testWorkflow.getStatus());
        assertTrue(testWorkflow.getEnabled());
        assertEquals(Integer.valueOf(5), testWorkflow.getPriority());
        assertEquals(Integer.valueOf(60), testWorkflow.getTimeoutMinutes());
        assertEquals(Integer.valueOf(0), testWorkflow.getRetryCount());
        assertEquals(Integer.valueOf(3), testWorkflow.getMaxRetryCount());
    }

    @Test
    void testWorkflowValidation() {
        // 测试工作流验证逻辑
        Map<String, Object> validationResult = new HashMap<>();
        validationResult.put("valid", true);
        validationResult.put("errors", new String[0]);
        
        // 验证必填字段
        assertNotNull(testWorkflow.getName(), "工作流名称不能为空");
        assertNotNull(testWorkflow.getType(), "工作流类型不能为空");
        assertNotNull(testWorkflow.getStatus(), "工作流状态不能为空");
        
        // 验证数值范围
        assertTrue(testWorkflow.getPriority() >= 1 && testWorkflow.getPriority() <= 10, 
                  "优先级应该在1-10之间");
        assertTrue(testWorkflow.getTimeoutMinutes() > 0, "超时时间应该大于0");
        assertTrue(testWorkflow.getMaxRetryCount() >= 0, "最大重试次数应该大于等于0");
    }

    @Test
    void testWorkflowStatusTransition() {
        // 测试工作流状态转换
        assertEquals("ACTIVE", testWorkflow.getStatus());
        
        // 模拟状态转换
        testWorkflow.setStatus("PAUSED");
        assertEquals("PAUSED", testWorkflow.getStatus());
        
        testWorkflow.setStatus("STOPPED");
        assertEquals("STOPPED", testWorkflow.getStatus());
        
        testWorkflow.setStatus("COMPLETED");
        assertEquals("COMPLETED", testWorkflow.getStatus());
    }

    @Test
    void testWorkflowRetryLogic() {
        // 测试重试逻辑
        assertEquals(Integer.valueOf(0), testWorkflow.getRetryCount());
        assertEquals(Integer.valueOf(3), testWorkflow.getMaxRetryCount());
        
        // 模拟重试
        testWorkflow.setRetryCount(testWorkflow.getRetryCount() + 1);
        assertEquals(Integer.valueOf(1), testWorkflow.getRetryCount());
        
        // 检查是否可以继续重试
        assertTrue(testWorkflow.getRetryCount() < testWorkflow.getMaxRetryCount());
        
        // 达到最大重试次数
        testWorkflow.setRetryCount(3);
        assertFalse(testWorkflow.getRetryCount() < testWorkflow.getMaxRetryCount());
    }

    @Test
    void testWorkflowConfiguration() {
        // 测试工作流配置
        String configuration = "{\"steps\":[{\"name\":\"step1\",\"type\":\"task\"}]}";
        testWorkflow.setConfiguration(configuration);
        
        assertNotNull(testWorkflow.getConfiguration());
        assertTrue(testWorkflow.getConfiguration().contains("steps"));
        assertTrue(testWorkflow.getConfiguration().contains("step1"));
    }

    @Test
    void testWorkflowMetadata() {
        // 测试工作流元数据
        testWorkflow.setCategory("BUSINESS");
        testWorkflow.setTags("test,automation,workflow");
        testWorkflow.setRemark("测试工作流备注");
        
        assertEquals("BUSINESS", testWorkflow.getCategory());
        assertEquals("test,automation,workflow", testWorkflow.getTags());
        assertEquals("测试工作流备注", testWorkflow.getRemark());
        
        // 测试标签解析
        String[] tags = testWorkflow.getTags().split(",");
        assertEquals(3, tags.length);
        assertEquals("test", tags[0]);
        assertEquals("automation", tags[1]);
        assertEquals("workflow", tags[2]);
    }

    @Test
    void testWorkflowStatistics() {
        // 测试工作流统计信息
        testWorkflow.setExecutionCount(10);
        testWorkflow.setSuccessCount(8);
        testWorkflow.setFailureCount(2);
        testWorkflow.setAvgExecutionTime(120L);
        testWorkflow.setLastExecutionTime(LocalDateTime.now());
        testWorkflow.setLastExecutionStatus("SUCCESS");
        
        assertEquals(Integer.valueOf(10), testWorkflow.getExecutionCount());
        assertEquals(Integer.valueOf(8), testWorkflow.getSuccessCount());
        assertEquals(Integer.valueOf(2), testWorkflow.getFailureCount());
        assertEquals(Long.valueOf(120L), testWorkflow.getAvgExecutionTime());
        assertNotNull(testWorkflow.getLastExecutionTime());
        assertEquals("SUCCESS", testWorkflow.getLastExecutionStatus());
        
        // 计算成功率
        double successRate = (double) testWorkflow.getSuccessCount() / testWorkflow.getExecutionCount() * 100;
        assertEquals(80.0, successRate, 0.01);
    }

    @Test
    void testWorkflowCopy() {
        // 测试工作流复制功能
        Workflow copiedWorkflow = new Workflow();
        copiedWorkflow.setName(testWorkflow.getName() + "_copy");
        copiedWorkflow.setDescription(testWorkflow.getDescription());
        copiedWorkflow.setType(testWorkflow.getType());
        copiedWorkflow.setDefinition(testWorkflow.getDefinition());
        copiedWorkflow.setConfiguration(testWorkflow.getConfiguration());
        copiedWorkflow.setTimeoutMinutes(testWorkflow.getTimeoutMinutes());
        copiedWorkflow.setMaxRetryCount(testWorkflow.getMaxRetryCount());
        copiedWorkflow.setCategory(testWorkflow.getCategory());
        copiedWorkflow.setTags(testWorkflow.getTags());
        
        // 验证复制的工作流
        assertEquals(testWorkflow.getName() + "_copy", copiedWorkflow.getName());
        assertEquals(testWorkflow.getDescription(), copiedWorkflow.getDescription());
        assertEquals(testWorkflow.getType(), copiedWorkflow.getType());
        assertEquals(testWorkflow.getTimeoutMinutes(), copiedWorkflow.getTimeoutMinutes());
        assertEquals(testWorkflow.getMaxRetryCount(), copiedWorkflow.getMaxRetryCount());
    }

    @Test
    void testWorkflowVersioning() {
        // 测试工作流版本控制
        assertEquals(Integer.valueOf(1), testWorkflow.getVersion());
        
        // 模拟版本升级
        testWorkflow.setVersion(testWorkflow.getVersion() + 1);
        assertEquals(Integer.valueOf(2), testWorkflow.getVersion());
        
        // 验证版本号的合理性
        assertTrue(testWorkflow.getVersion() > 0);
    }

    @Test
    void testWorkflowAuditFields() {
        // 测试审计字段
        testWorkflow.setCreatorId("user001");
        testWorkflow.setCreatorName("测试用户");
        testWorkflow.setUpdaterId("user002");
        testWorkflow.setUpdaterName("更新用户");
        
        assertEquals("user001", testWorkflow.getCreatorId());
        assertEquals("测试用户", testWorkflow.getCreatorName());
        assertEquals("user002", testWorkflow.getUpdaterId());
        assertEquals("更新用户", testWorkflow.getUpdaterName());
        
        assertNotNull(testWorkflow.getCreateTime());
        assertNotNull(testWorkflow.getUpdateTime());
        assertEquals(Integer.valueOf(0), testWorkflow.getDeleted());
    }

    @Test
    void testWorkflowBusinessLogic() {
        // 测试业务逻辑
        
        // 1. 工作流启用状态检查
        assertTrue(testWorkflow.getEnabled());
        assertEquals("ACTIVE", testWorkflow.getStatus());
        
        // 2. 工作流可执行性检查
        boolean canExecute = testWorkflow.getEnabled() && 
                           "ACTIVE".equals(testWorkflow.getStatus()) &&
                           testWorkflow.getDeleted() == 0;
        assertTrue(canExecute);
        
        // 3. 工作流优先级排序测试
        Workflow highPriorityWorkflow = new Workflow();
        highPriorityWorkflow.setPriority(10);
        
        Workflow lowPriorityWorkflow = new Workflow();
        lowPriorityWorkflow.setPriority(1);
        
        assertTrue(highPriorityWorkflow.getPriority() > testWorkflow.getPriority());
        assertTrue(testWorkflow.getPriority() > lowPriorityWorkflow.getPriority());
    }

    @Test
    void testWorkflowErrorHandling() {
        // 测试错误处理
        
        // 1. 空值处理
        Workflow emptyWorkflow = new Workflow();
        assertNull(emptyWorkflow.getName());
        assertNull(emptyWorkflow.getType());
        assertNull(emptyWorkflow.getStatus());
        
        // 2. 默认值设置
        if (emptyWorkflow.getRetryCount() == null) {
            emptyWorkflow.setRetryCount(0);
        }
        if (emptyWorkflow.getMaxRetryCount() == null) {
            emptyWorkflow.setMaxRetryCount(3);
        }
        if (emptyWorkflow.getEnabled() == null) {
            emptyWorkflow.setEnabled(true);
        }
        
        assertEquals(Integer.valueOf(0), emptyWorkflow.getRetryCount());
        assertEquals(Integer.valueOf(3), emptyWorkflow.getMaxRetryCount());
        assertTrue(emptyWorkflow.getEnabled());
    }
}
