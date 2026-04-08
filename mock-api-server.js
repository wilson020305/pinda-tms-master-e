const express = require('express');
const cors = require('cors');
const mysql = require('mysql2/promise');

const app = express();
const PORT = 8191;

// 中间件
app.use(cors());
app.use(express.json());

// 数据库连接配置
const dbConfig = {
  host: 'localhost',
  user: 'root',
  password: '123456',
  database: 'pinda_tms',
  charset: 'utf8mb4'
};

// 创建数据库连接池
let pool;
try {
  pool = mysql.createPool({
    ...dbConfig,
    waitForConnections: true,
    connectionLimit: 10,
    queueLimit: 0
  });
  console.log('数据库连接池创建成功');
} catch (error) {
  console.error('数据库连接失败:', error);
}

// 健康检查
app.get('/tms-api/test/health', (req, res) => {
  res.json({
    status: 'OK',
    message: 'TMS API服务运行正常',
    timestamp: new Date().toISOString(),
    version: '1.0.0'
  });
});

// 用户登录
app.post('/tms-api/authority/user/login', async (req, res) => {
  try {
    const { account, password } = req.body;
    
    if (!pool) {
      return res.json({
        code: 200,
        data: {
          id: 'mock_user_001',
          account: account,
          name: '测试用户',
          token: 'mock_token_' + Date.now(),
          roles: ['USER'],
          permissions: ['ORDER_CREATE', 'ORDER_VIEW']
        },
        msg: '登录成功（模拟数据）'
      });
    }

    // 查询用户
    const [rows] = await pool.execute(
      'SELECT * FROM pd_auth_user WHERE account = ? AND password = ?',
      [account, password]
    );

    if (rows.length > 0) {
      const user = rows[0];
      res.json({
        code: 200,
        data: {
          id: user.id,
          account: user.account,
          name: user.name,
          token: 'token_' + Date.now(),
          roles: ['USER'],
          permissions: ['ORDER_CREATE', 'ORDER_VIEW']
        },
        msg: '登录成功'
      });
    } else {
      res.json({
        code: 400,
        msg: '用户名或密码错误'
      });
    }
  } catch (error) {
    console.error('登录错误:', error);
    res.json({
      code: 500,
      msg: '登录失败: ' + error.message
    });
  }
});

// 获取用户信息
app.get('/tms-api/authority/user/:id', async (req, res) => {
  try {
    const userId = req.params.id;
    
    if (!pool) {
      return res.json({
        code: 200,
        data: {
          id: userId,
          account: 'test_user',
          name: '测试用户',
          phone: '13800138000',
          email: 'test@example.com'
        },
        msg: '获取成功（模拟数据）'
      });
    }

    const [rows] = await pool.execute(
      'SELECT * FROM pd_auth_user WHERE id = ?',
      [userId]
    );

    if (rows.length > 0) {
      res.json({
        code: 200,
        data: rows[0],
        msg: '获取成功'
      });
    } else {
      res.json({
        code: 404,
        msg: '用户不存在'
      });
    }
  } catch (error) {
    console.error('获取用户信息错误:', error);
    res.json({
      code: 500,
      msg: '获取失败: ' + error.message
    });
  }
});

// 订单列表
app.get('/tms-api/oms-api/order/page', async (req, res) => {
  try {
    const { page = 1, size = 10 } = req.query;
    
    if (!pool) {
      // 模拟数据
      const mockOrders = [
        {
          id: 'O001',
          orderNo: 'TMS20250118001',
          status: 1,
          statusText: '待处理',
          senderName: '张三',
          senderPhone: '13800138001',
          receiverName: '李四',
          receiverPhone: '13900139001',
          totalAmount: 156.50,
          createTime: '2025-01-18 10:30:00'
        },
        {
          id: 'O002',
          orderNo: 'TMS20250118002',
          status: 4,
          statusText: '运输中',
          senderName: '王五',
          senderPhone: '13800138003',
          receiverName: '赵六',
          receiverPhone: '13900139002',
          totalAmount: 289.00,
          createTime: '2025-01-18 09:15:00'
        }
      ];

      return res.json({
        code: 200,
        data: {
          records: mockOrders,
          total: mockOrders.length,
          size: parseInt(size),
          current: parseInt(page),
          pages: 1
        },
        msg: '查询成功（模拟数据）'
      });
    }

    // 实际数据库查询
    const offset = (page - 1) * size;
    const [rows] = await pool.execute(
      'SELECT * FROM pd_order LIMIT ? OFFSET ?',
      [parseInt(size), offset]
    );

    const [countResult] = await pool.execute('SELECT COUNT(*) as total FROM pd_order');
    const total = countResult[0].total;

    res.json({
      code: 200,
      data: {
        records: rows,
        total: total,
        size: parseInt(size),
        current: parseInt(page),
        pages: Math.ceil(total / size)
      },
      msg: '查询成功'
    });
  } catch (error) {
    console.error('获取订单列表错误:', error);
    res.json({
      code: 500,
      msg: '查询失败: ' + error.message
    });
  }
});

// 创建订单
app.post('/tms-api/oms-api/order', async (req, res) => {
  try {
    const orderData = req.body;
    
    if (!pool) {
      // 模拟创建
      const mockOrder = {
        id: 'O' + Date.now(),
        orderNo: 'TMS' + new Date().toISOString().slice(0, 10).replace(/-/g, '') + Math.floor(Math.random() * 1000),
        status: 1,
        statusText: '待处理',
        createTime: new Date().toISOString(),
        ...orderData
      };

      return res.json({
        code: 200,
        data: mockOrder,
        msg: '创建成功（模拟数据）'
      });
    }

    // 实际数据库插入
    const orderNo = 'TMS' + new Date().toISOString().slice(0, 10).replace(/-/g, '') + Math.floor(Math.random() * 1000);
    const [result] = await pool.execute(
      'INSERT INTO pd_order (order_no, sender_name, sender_phone, receiver_name, receiver_phone, total_amount, status, create_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?)',
      [orderNo, orderData.senderName, orderData.senderPhone, orderData.receiverName, orderData.receiverPhone, orderData.totalAmount, 1, new Date()]
    );

    res.json({
      code: 200,
      data: {
        id: result.insertId,
        orderNo: orderNo,
        ...orderData,
        status: 1,
        statusText: '待处理',
        createTime: new Date().toISOString()
      },
      msg: '创建成功'
    });
  } catch (error) {
    console.error('创建订单错误:', error);
    res.json({
      code: 500,
      msg: '创建失败: ' + error.message
    });
  }
});

// 价格计算
app.post('/tms-api/order/calculate-price', (req, res) => {
  try {
    const { weight = 2.5, volume = 0.1, distance = 100 } = req.query;
    
    // 简单的价格计算逻辑
    const basePrice = 50;
    const weightPrice = parseFloat(weight) * 8;
    const volumePrice = parseFloat(volume) * 100;
    const distancePrice = parseFloat(distance) * 0.5;
    
    const totalPrice = basePrice + weightPrice + volumePrice + distancePrice;

    res.json({
      code: 200,
      data: {
        totalPrice: Math.round(totalPrice * 100) / 100,
        details: {
          basePrice: basePrice,
          weightPrice: weightPrice,
          volumePrice: volumePrice,
          distancePrice: distancePrice
        }
      },
      msg: '计算成功'
    });
  } catch (error) {
    console.error('价格计算错误:', error);
    res.json({
      code: 500,
      msg: '计算失败: ' + error.message
    });
  }
});

// 通用错误处理
app.use((err, req, res, next) => {
  console.error('服务器错误:', err);
  res.status(500).json({
    code: 500,
    msg: '服务器内部错误'
  });
});

// 404处理
app.use((req, res) => {
  res.status(404).json({
    code: 404,
    msg: '接口不存在: ' + req.path
  });
});

// 启动服务器
app.listen(PORT, () => {
  console.log(`🚀 TMS Mock API服务器启动成功!`);
  console.log(`📍 服务地址: http://localhost:${PORT}`);
  console.log(`🔍 健康检查: http://localhost:${PORT}/tms-api/test/health`);
  console.log(`📊 数据库状态: ${pool ? '已连接' : '未连接（使用模拟数据）'}`);
});
