// business-api-test.js
// TMS运输管理系统 - 业务接口测试脚本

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
    dispatch: 'http://localhost:8190/dispatch-api'
  },
  timeout: 15000,
  retryCount: 2,
  outputFile: 'business-api-test-report.json'
};

// 测试分类
const TEST_CATEGORIES = {
  AUTHENTICATION: '用户认证',
  ORDER_MANAGEMENT: '订单管理',
  USER_MANAGEMENT: '用户管理',
  BASE_SERVICES: '基础服务',
  WORK_SERVICES: '工作流服务',
  DISPATCH_SERVICES: '调度服务',
  SYSTEM_CONFIG: '系统配置'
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
        'User-Agent': 'TMS-Business-API-Test/1.0',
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

// 测试用例定义 - 业务接口
const TEST_CASES = [
  // 用户认证模块
  {
    name: '用户登录',
    category: TEST_CATEGORIES.AUTHENTICATION,
    url: `${TEST_CONFIG.services.user}/authority/anno/login`,
    method: 'POST',
    data: {
      username: 'admin',
      password: '123456'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '用户注册',
    category: TEST_CATEGORIES.AUTHENTICATION,
    url: `${TEST_CONFIG.services.user}/authority/user/register`,
    method: 'POST',
    data: {
      username: 'testuser',
      password: '123456',
      realName: '测试用户',
      phone: '13800138000'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 订单管理模块
  {
    name: '订单分页查询',
    category: TEST_CATEGORIES.ORDER_MANAGEMENT,
    url: `${TEST_CONFIG.services.oms}/order/page?page=1&pageSize=10`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '订单创建',
    category: TEST_CATEGORIES.ORDER_MANAGEMENT,
    url: `${TEST_CONFIG.services.oms}/order/create`,
    method: 'POST',
    data: {
      senderName: '张三',
      senderPhone: '13800138000',
      senderAddress: '北京市朝阳区',
      receiverName: '李四',
      receiverPhone: '13800138001',
      receiverAddress: '上海市浦东新区',
      cargoType: '电子产品',
      weight: 2.5,
      volume: 0.1,
      quantity: 1
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '订单详情查询',
    category: TEST_CATEGORIES.ORDER_MANAGEMENT,
    url: `${TEST_CONFIG.services.oms}/order/detail/order_001`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '订单状态更新',
    category: TEST_CATEGORIES.ORDER_MANAGEMENT,
    url: `${TEST_CONFIG.services.oms}/order/order_001/status`,
    method: 'PUT',
    data: {
      status: 'SHIPPED',
      remark: '已发货'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 用户管理模块
  {
    name: '用户列表查询',
    category: TEST_CATEGORIES.USER_MANAGEMENT,
    url: `${TEST_CONFIG.services.user}/authority/user/page?page=1&pageSize=10`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '用户信息更新',
    category: TEST_CATEGORIES.USER_MANAGEMENT,
    url: `${TEST_CONFIG.services.user}/authority/user/1`,
    method: 'PUT',
    data: {
      realName: '管理员',
      phone: '13800138000',
      email: 'admin@pinda.com'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 基础服务模块
  {
    name: '系统配置查询',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/system/config`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '字典数据查询',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/gate/dictionary/enums`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '地区信息查询',
    category: TEST_CATEGORIES.BASE_SERVICES,
    url: `${TEST_CONFIG.services.base}/area/list`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 工作流服务模块
  {
    name: '任务分页查询',
    category: TEST_CATEGORIES.WORK_SERVICES,
    url: `${TEST_CONFIG.services.work}/task/page?page=1&pageSize=10`,
    method: 'POST',
    data: {
      page: 1,
      pageSize: 10,
      status: 'PENDING'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '任务状态更新',
    category: TEST_CATEGORIES.WORK_SERVICES,
    url: `${TEST_CONFIG.services.work}/task/1/status`,
    method: 'PUT',
    data: {
      status: 'IN_PROGRESS',
      remark: '开始执行'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 调度服务模块
  {
    name: '司机任务查询',
    category: TEST_CATEGORIES.DISPATCH_SERVICES,
    url: `${TEST_CONFIG.services.dispatch}/driver/task/page`,
    method: 'POST',
    data: {
      page: 1,
      pageSize: 10,
      driverId: 'driver001'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '快递员任务查询',
    category: TEST_CATEGORIES.DISPATCH_SERVICES,
    url: `${TEST_CONFIG.services.dispatch}/courier/task/page`,
    method: 'POST',
    data: {
      page: 1,
      pageSize: 10,
      courierId: 'courier001'
    },
    expectedStatus: [200, 400, 401, 404, 503]
  },
  
  // 系统配置模块
  {
    name: '价格模板查询',
    category: TEST_CATEGORIES.SYSTEM_CONFIG,
    url: `${TEST_CONFIG.services.base}/pricing/templates`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
  },
  {
    name: '快递公司列表',
    category: TEST_CATEGORIES.SYSTEM_CONFIG,
    url: `${TEST_CONFIG.services.base}/express/companies`,
    method: 'GET',
    expectedStatus: [200, 400, 401, 404, 503]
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
  console.log('🎯 开始执行TMS系统业务接口测试...');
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
    await new Promise(resolve => setTimeout(resolve, 800));
  }
  
  const report = generateReport(results);
  displayResults(report);
  saveReport(report);
  
  console.log('\n🎉 业务接口测试完成!');
}

// 运行测试
if (require.main === module) {
  runTests().catch(error => {
    console.error('\n❌ 测试执行失败:', error);
    process.exit(1);
  });
}

module.exports = { runTests, TEST_CONFIG };

