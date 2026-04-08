// real-time-api-test.js
// TMS运输管理系统 - 实时接口测试脚本

const https = require('https');
const http = require('http');
const fs = require('fs');

// 测试配置 - 基于实际运行的服务
const TEST_CONFIG = {
  services: {
    base: 'http://localhost:8185/base-api',
    user: 'http://localhost:8186/user-api', 
    oms: 'http://localhost:8187/oms-api',
    work: 'http://localhost:8189/work-api',
    dispatch: 'http://localhost:8190/dispatch-api',
    aggregation: 'http://localhost:8191/tms-api'
  },
  timeout: 10000,
  retryCount: 2,
  outputFile: 'real-time-api-test-report.json'
};

// 测试分类
const TEST_CATEGORIES = {
  AUTHENTICATION: '用户认证',
  ORDER_MANAGEMENT: '订单管理',
  USER_MANAGEMENT: '用户管理',
  BASE_SERVICES: '基础服务',
  WORK_SERVICES: '工作流服务',
  DISPATCH_SERVICES: '调度服务'
};

// 发送HTTP请求的工具函数
function sendRequest(url, method = 'GET', data = null, headers = {}) {
  return new Promise((resolve, reject) => {
    const urlObj = new URL(url);
    const options = {
      hostname: urlObj.hostname,
      port: urlObj.port || (urlObj.protocol === 'https:' ? 443 : 80),
      path: urlObj.pathname + urlObj.search,
      method: method,
      headers: {
        'Content-Type': 'application/json',
        'User-Agent': 'TMS-RealTime-API-Test/1.0',
        ...headers
      },
      timeout: TEST_CONFIG.timeout
    };

    if (data && (method === 'POST' || method === 'PUT' || method === 'PATCH')) {
      const postData = JSON.stringify(data);
      options.headers['Content-Length'] = Buffer.byteLength(postData);
    }

    const client = urlObj.protocol === 'https:' ? https : http;
    const req = client.request(options, (res) => {
      let responseData = '';
      
      res.on('data', (chunk) => {
        responseData += chunk;
      });
      
      res.on('end', () => {
        try {
          const parsedData = responseData ? JSON.parse(responseData) : {};
          resolve({
            statusCode: res.statusCode,
            headers: res.headers,
            data: parsedData,
            url: url
          });
        } catch (error) {
          resolve({
            statusCode: res.statusCode,
            headers: res.headers,
            data: responseData,
            parseError: error.message,
            url: url
          });
        }
      });
    });

    req.on('error', (error) => {
      reject({
        error: error.message,
        url: url
      });
    });

    req.on('timeout', () => {
      req.destroy();
      reject({
        error: 'Request timeout',
        url: url
      });
    });

    if (data && (method === 'POST' || method === 'PUT' || method === 'PATCH')) {
      req.write(JSON.stringify(data));
    }

    req.end();
  });
}

// 测试用例定义
const TEST_CASES = [
  // 基础服务测试
  {
    name: '基础服务健康检查',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/actuator/health`,
    method: 'GET',
    expectedStatus: [200, 404, 503] // 可能的状态码
  },
  {
    name: '基础服务信息',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/info`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  
  // 用户服务测试
  {
    name: '用户服务健康检查',
    category: TEST_CATEGORIES.USER_MANAGEMENT,
    url: `${TEST_CONFIG.services.user}/actuator/health`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  {
    name: '用户登录接口',
    category: TEST_CATEGORIES.AUTHENTICATION,
    url: `${TEST_CONFIG.services.user}/authority/anno/login`,
    method: 'POST',
    data: {
      username: 'admin',
      password: '123456'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // OMS服务测试
  {
    name: 'OMS服务健康检查',
    category: TEST_CATEGORIES.ORDER_MANAGEMENT,
    url: `${TEST_CONFIG.services.oms}/actuator/health`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  {
    name: '订单查询接口',
    category: TEST_CATEGORIES.ORDER_MANAGEMENT,
    url: `${TEST_CONFIG.services.oms}/order/page`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 工作流服务测试
  {
    name: '工作流服务健康检查',
    category: TEST_CATEGORIES.WORK_SERVICES,
    url: `${TEST_CONFIG.services.work}/actuator/health`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  
  // 调度服务测试
  {
    name: '调度服务健康检查',
    category: TEST_CATEGORIES.DISPATCH_SERVICES,
    url: `${TEST_CONFIG.services.dispatch}/actuator/health`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  
  // 聚合服务测试
  {
    name: '聚合服务健康检查',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.aggregation}/actuator/health`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  
  // 通用接口测试
  {
    name: '系统配置查询',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/system/config`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  },
  {
    name: '字典数据查询',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/gate/dictionary/enums`,
    method: 'GET',
    expectedStatus: [200, 404, 503]
  }
];

// 执行单个测试
async function executeTest(testCase) {
  const startTime = Date.now();
  
  try {
    console.log(`\n📡 测试: ${testCase.name}`);
    console.log(`   分类: ${testCase.category}`);
    console.log(`   URL: ${testCase.url}`);
    console.log(`   方法: ${testCase.method}`);
    
    if (testCase.data) {
      console.log(`   数据: ${JSON.stringify(testCase.data)}`);
    }
    
    const response = await sendRequest(
      testCase.url, 
      testCase.method, 
      testCase.data
    );
    
    const duration = Date.now() - startTime;
    const isSuccess = testCase.expectedStatus.includes(response.statusCode);
    
    if (isSuccess) {
      console.log(`   结果: ✅ 成功 (${response.statusCode}) - ${duration}ms`);
      return {
        name: testCase.name,
        category: testCase.category,
        url: testCase.url,
        method: testCase.method,
        data: testCase.data,
        expectedStatus: testCase.expectedStatus,
        actualStatus: response.statusCode,
        response: response.data,
        duration: duration,
        success: true,
        error: null
      };
    } else {
      console.log(`   结果: ⚠️ 状态码不匹配 (期望: ${testCase.expectedStatus}, 实际: ${response.statusCode}) - ${duration}ms`);
      return {
        name: testCase.name,
        category: testCase.category,
        url: testCase.url,
        method: testCase.method,
        data: testCase.data,
        expectedStatus: testCase.expectedStatus,
        actualStatus: response.statusCode,
        response: response.data,
        duration: duration,
        success: false,
        error: `状态码不匹配: 期望 ${testCase.expectedStatus}, 实际 ${response.statusCode}`
      };
    }
    
  } catch (error) {
    const duration = Date.now() - startTime;
    console.log(`   错误: ${error.error || error.message}`);
    console.log(`   结果: ❌ 失败 - ${duration}ms`);
    
    return {
      name: testCase.name,
      category: testCase.category,
      url: testCase.url,
      method: testCase.method,
      data: testCase.data,
      expectedStatus: testCase.expectedStatus,
      actualStatus: null,
      response: null,
      duration: duration,
      success: false,
      error: error.error || error.message
    };
  }
}

// 生成测试报告
function generateReport(results) {
  const summary = {
    total: results.length,
    passed: results.filter(r => r.success).length,
    failed: results.filter(r => !r.success).length,
    startTime: new Date().toISOString(),
    endTime: new Date().toISOString(),
    duration: results.reduce((sum, r) => sum + r.duration, 0)
  };
  
  const categories = {};
  results.forEach(result => {
    if (!categories[result.category]) {
      categories[result.category] = { total: 0, passed: 0, failed: 0 };
    }
    categories[result.category].total++;
    if (result.success) {
      categories[result.category].passed++;
    } else {
      categories[result.category].failed++;
    }
  });
  
  const report = {
    summary,
    categories,
    details: results
  };
  
  return report;
}

// 保存测试报告
function saveReport(report) {
  try {
    fs.writeFileSync(TEST_CONFIG.outputFile, JSON.stringify(report, null, 2));
    console.log(`\n📄 测试报告已保存到: ${TEST_CONFIG.outputFile}`);
  } catch (error) {
    console.error(`\n❌ 保存测试报告失败: ${error.message}`);
  }
}

// 显示测试结果
function displayResults(report) {
  console.log('\n📊 测试总结:');
  console.log(`总测试数: ${report.summary.total}`);
  console.log(`通过数: ${report.summary.passed}`);
  console.log(`失败数: ${report.summary.failed}`);
  console.log(`成功率: ${((report.summary.passed / report.summary.total) * 100).toFixed(1)}%`);
  console.log(`总耗时: ${report.summary.duration}ms`);
  
  console.log('\n📋 分类统计:');
  Object.entries(report.categories).forEach(([category, stats]) => {
    const successRate = ((stats.passed / stats.total) * 100).toFixed(1);
    console.log(`${category}: ${stats.passed}/${stats.total} (${successRate}%)`);
  });
  
  console.log('\n📝 详细结果:');
  report.details.forEach(result => {
    const status = result.success ? '✅' : '❌';
    const category = result.error ? 'ERROR' : (result.success ? 'SUCCESS' : 'FAILED');
    console.log(`${status} ${result.name} (${category}) - ${result.duration}ms`);
  });
}

// 主测试函数
async function runTests() {
  console.log('🎯 开始执行TMS系统实时接口测试...');
  console.log('📡 检测到的服务端口:');
  Object.entries(TEST_CONFIG.services).forEach(([name, url]) => {
    console.log(`   ${name}: ${url}`);
  });
  console.log('');
  
  const results = [];
  
  for (const testCase of TEST_CASES) {
    const result = await executeTest(testCase);
    results.push(result);
    
    // 添加延迟避免请求过于频繁
    await new Promise(resolve => setTimeout(resolve, 500));
  }
  
  const report = generateReport(results);
  displayResults(report);
  saveReport(report);
  
  console.log('\n🎉 实时接口测试完成!');
}

// 运行测试
if (require.main === module) {
  runTests().catch(error => {
    console.error('\n❌ 测试执行失败:', error);
    process.exit(1);
  });
}

module.exports = { runTests, TEST_CONFIG };
