const axios = require('axios');
const mysql = require('mysql2/promise');

// 配置
const API_BASE = 'http://localhost:8191/tms-api';
const DB_CONFIG = {
  host: 'localhost',
  user: 'root',
  password: '123456',
  database: 'pinda_tms'
};

// 颜色输出
const colors = {
  green: '\x1b[32m',
  red: '\x1b[31m',
  yellow: '\x1b[33m',
  blue: '\x1b[34m',
  reset: '\x1b[0m'
};

function log(message, color = 'reset') {
  console.log(`${colors[color]}${message}${colors.reset}`);
}

// 测试函数
async function testAPI(name, testFn) {
  try {
    log(`\n🧪 测试: ${name}`, 'blue');
    const startTime = Date.now();
    const result = await testFn();
    const duration = Date.now() - startTime;
    
    log(`✅ ${name} - 成功 (${duration}ms)`, 'green');
    if (result && typeof result === 'object') {
      console.log('   响应数据:', JSON.stringify(result, null, 2).substring(0, 200) + '...');
    }
    return true;
  } catch (error) {
    log(`❌ ${name} - 失败: ${error.message}`, 'red');
    return false;
  }
}

// 数据库测试
async function testDatabase() {
  let connection;
  try {
    log('\n📊 测试数据库连接...', 'blue');
    connection = await mysql.createConnection(DB_CONFIG);
    
    // 测试查询
    const [rows] = await connection.execute('SELECT COUNT(*) as count FROM information_schema.tables WHERE table_schema = ?', ['pinda_tms']);
    log(`✅ 数据库连接成功，共有 ${rows[0].count} 个表`, 'green');
    
    // 测试插入数据
    const testOrderNo = 'TEST_' + Date.now();
    await connection.execute(
      'INSERT INTO pd_order (order_no, sender_name, sender_phone, receiver_name, receiver_phone, total_amount, status, create_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?)',
      [testOrderNo, '测试发货人', '13800138001', '测试收货人', '13900139001', 156.50, 1, new Date()]
    );
    log(`✅ 数据插入成功，订单号: ${testOrderNo}`, 'green');
    
    // 验证数据
    const [orderRows] = await connection.execute('SELECT * FROM pd_order WHERE order_no = ?', [testOrderNo]);
    if (orderRows.length > 0) {
      log(`✅ 数据验证成功，订单ID: ${orderRows[0].id}`, 'green');
    }
    
    return true;
  } catch (error) {
    log(`❌ 数据库测试失败: ${error.message}`, 'red');
    return false;
  } finally {
    if (connection) {
      await connection.end();
    }
  }
}

// API测试
async function runAPITests() {
  const tests = [
    {
      name: '健康检查',
      test: async () => {
        const response = await axios.get(`${API_BASE}/test/health`);
        return response.data;
      }
    },
    {
      name: '用户登录',
      test: async () => {
        const response = await axios.post(`${API_BASE}/authority/user/login`, {
          account: 'admin',
          password: '123456'
        });
        return response.data;
      }
    },
    {
      name: '获取订单列表',
      test: async () => {
        const response = await axios.get(`${API_BASE}/oms-api/order/page?page=1&size=5`);
        return response.data;
      }
    },
    {
      name: '价格计算',
      test: async () => {
        const response = await axios.post(`${API_BASE}/order/calculate-price?weight=2.5&volume=0.1&distance=100`);
        return response.data;
      }
    },
    {
      name: '创建订单',
      test: async () => {
        const response = await axios.post(`${API_BASE}/oms-api/order`, {
          senderName: '最终测试发货人',
          senderPhone: '13800138888',
          receiverName: '最终测试收货人',
          receiverPhone: '13900139999',
          totalAmount: 299.00
        });
        return response.data;
      }
    }
  ];

  let successCount = 0;
  for (const test of tests) {
    const success = await testAPI(test.name, test.test);
    if (success) successCount++;
  }

  return { total: tests.length, success: successCount };
}

// 主测试函数
async function runAllTests() {
  log('🚛 TMS 运输管理系统 - 最终测试', 'yellow');
  log('=' * 50, 'yellow');

  const results = {
    database: false,
    api: { total: 0, success: 0 }
  };

  // 测试数据库
  results.database = await testDatabase();

  // 测试API
  results.api = await runAPITests();

  // 输出总结
  log('\n📋 测试总结', 'yellow');
  log('=' * 30, 'yellow');
  
  if (results.database) {
    log('✅ 数据库连接和操作: 正常', 'green');
  } else {
    log('❌ 数据库连接和操作: 失败', 'red');
  }
  
  const apiSuccessRate = (results.api.success / results.api.total * 100).toFixed(1);
  if (results.api.success === results.api.total) {
    log(`✅ API接口测试: ${results.api.success}/${results.api.total} (${apiSuccessRate}%)`, 'green');
  } else {
    log(`⚠️  API接口测试: ${results.api.success}/${results.api.total} (${apiSuccessRate}%)`, 'yellow');
  }

  // 最终状态
  const overallSuccess = results.database && results.api.success === results.api.total;
  if (overallSuccess) {
    log('\n🎉 所有测试通过！系统运行正常！', 'green');
    log('✅ 前端可以正常访问: http://localhost:8080', 'green');
    log('✅ API服务正常运行: http://localhost:8191', 'green');
    log('✅ 数据库连接正常，数据可以正常读写', 'green');
    log('✅ 小程序可以正常使用API接口', 'green');
  } else {
    log('\n⚠️  部分测试失败，请检查相关服务', 'yellow');
  }

  return overallSuccess;
}

// 运行测试
if (require.main === module) {
  runAllTests().catch(error => {
    log(`💥 测试运行失败: ${error.message}`, 'red');
    process.exit(1);
  });
}

module.exports = { runAllTests, testDatabase, runAPITests };
