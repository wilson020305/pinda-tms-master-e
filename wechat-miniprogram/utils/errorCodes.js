// utils/errorCodes.js

/**
 * 统一错误码管理
 * 建立完整的错误码映射体系
 */

// 确保__route__变量存在
if (typeof __route__ === 'undefined') {
  global.__route__ = '';
}

/**
 * 错误码常量定义
 */
const ERROR_CODES = {
  // ========== 通用错误码 ==========
  SUCCESS: 200,                    // 成功
  BAD_REQUEST: 400,                // 请求参数错误
  UNAUTHORIZED: 401,               // 未授权访问
  FORBIDDEN: 403,                  // 禁止访问
  NOT_FOUND: 404,                  // 资源不存在
  METHOD_NOT_ALLOWED: 405,         // 请求方法不允许
  REQUEST_TIMEOUT: 408,            // 请求超时
  CONFLICT: 409,                   // 资源冲突
  UNPROCESSABLE_ENTITY: 422,       // 请求格式错误
  TOO_MANY_REQUESTS: 429,          // 请求过于频繁
  INTERNAL_SERVER_ERROR: 500,      // 服务器内部错误
  BAD_GATEWAY: 502,                // 网关错误
  SERVICE_UNAVAILABLE: 503,        // 服务不可用
  GATEWAY_TIMEOUT: 504,            // 网关超时

  // ========== 用户认证错误码 (1000-1999) ==========
  USER_NOT_FOUND: 1001,            // 用户不存在
  INVALID_PASSWORD: 1002,          // 密码错误
  ACCOUNT_DISABLED: 1003,          // 账号已被禁用
  ACCOUNT_LOCKED: 1004,            // 账号已被锁定
  TOKEN_EXPIRED: 1005,             // 登录已过期
  INSUFFICIENT_PERMISSIONS: 1006,   // 权限不足
  INVALID_TOKEN: 1007,             // 无效的令牌
  TOKEN_MISSING: 1008,             // 缺少令牌
  SESSION_EXPIRED: 1009,           // 会话已过期
  LOGIN_REQUIRED: 1010,            // 需要登录
  MULTI_LOGIN_DETECTED: 1011,      // 检测到多地登录
  PASSWORD_WEAK: 1012,             // 密码强度不够
  ACCOUNT_NOT_ACTIVATED: 1013,     // 账号未激活
  VERIFICATION_CODE_INVALID: 1014, // 验证码无效
  VERIFICATION_CODE_EXPIRED: 1015, // 验证码已过期

  // ========== 订单管理错误码 (2000-2999) ==========
  ORDER_NOT_FOUND: 2001,           // 订单不存在
  ORDER_STATUS_INVALID: 2002,      // 订单状态不允许操作
  ORDER_ALREADY_EXISTS: 2003,      // 订单已存在
  ORDER_INFO_INCOMPLETE: 2004,     // 订单信息不完整
  ORDER_AMOUNT_INVALID: 2005,      // 订单金额错误
  ORDER_EXPIRED: 2006,             // 订单已过期
  ORDER_CANCELLED: 2007,           // 订单已取消
  ORDER_PROCESSING: 2008,          // 订单正在处理中
  ORDER_DELIVERY_FAILED: 2009,     // 订单配送失败
  ORDER_PAYMENT_FAILED: 2010,      // 订单支付失败
  ORDER_REFUND_FAILED: 2011,       // 订单退款失败
  ORDER_MODIFY_FORBIDDEN: 2012,    // 订单不允许修改
  ORDER_DELETE_FORBIDDEN: 2013,    // 订单不允许删除
  ORDER_ASSIGN_FAILED: 2014,       // 订单分配失败
  ORDER_ROUTE_INVALID: 2015,       // 订单路线无效

  // ========== 客户管理错误码 (3000-3999) ==========
  CUSTOMER_NOT_FOUND: 3001,        // 客户不存在
  CUSTOMER_INFO_INCOMPLETE: 3002,  // 客户信息不完整
  CUSTOMER_DISABLED: 3003,         // 客户已被禁用
  CUSTOMER_CREDIT_INSUFFICIENT: 3004, // 客户信用额度不足
  CUSTOMER_ALREADY_EXISTS: 3005,   // 客户已存在
  CUSTOMER_TYPE_INVALID: 3006,     // 客户类型无效
  CUSTOMER_STATUS_INVALID: 3007,   // 客户状态无效
  CUSTOMER_DELETE_FORBIDDEN: 3008, // 客户不允许删除
  CUSTOMER_MODIFY_FORBIDDEN: 3009, // 客户不允许修改
  CUSTOMER_BLACKLISTED: 3010,      // 客户已被拉黑
  CUSTOMER_CONTACT_INVALID: 3011,  // 客户联系方式无效
  CUSTOMER_ADDRESS_INVALID: 3012,  // 客户地址无效
  CUSTOMER_COMPANY_INVALID: 3013,  // 客户公司信息无效
  CUSTOMER_LEVEL_INVALID: 3014,    // 客户等级无效
  CUSTOMER_REGION_RESTRICTED: 3015, // 客户地区受限

  // ========== 文件处理错误码 (4000-4999) ==========
  FILE_UPLOAD_FAILED: 4001,        // 文件上传失败
  FILE_TYPE_NOT_SUPPORTED: 4002,   // 文件格式不支持
  FILE_SIZE_EXCEEDED: 4003,        // 文件大小超限
  FILE_NOT_FOUND: 4004,            // 文件不存在
  FILE_CORRUPTED: 4005,            // 文件已损坏
  FILE_ACCESS_DENIED: 4006,        // 文件访问被拒绝
  FILE_STORAGE_FULL: 4007,         // 存储空间已满
  FILE_NAME_INVALID: 4008,         // 文件名无效
  FILE_DOWNLOAD_FAILED: 4009,      // 文件下载失败
  FILE_PROCESSING_FAILED: 4010,    // 文件处理失败
  IMAGE_FORMAT_INVALID: 4011,      // 图片格式无效
  IMAGE_SIZE_INVALID: 4012,        // 图片尺寸无效
  DOCUMENT_PARSE_FAILED: 4013,     // 文档解析失败
  ATTACHMENT_MISSING: 4014,        // 附件缺失
  MEDIA_ENCODING_FAILED: 4015,     // 媒体编码失败

  // ========== 数据处理错误码 (5000-5999) ==========
  DATABASE_CONNECTION_FAILED: 5001, // 数据库连接失败
  DATA_VALIDATION_FAILED: 5002,    // 数据验证失败
  DATA_DUPLICATE: 5003,            // 数据重复
  DATA_NOT_FOUND: 5004,            // 数据不存在
  DATA_CONSTRAINT_VIOLATION: 5005, // 数据约束违反
  DATA_TRANSACTION_FAILED: 5006,   // 数据事务失败
  DATA_BACKUP_FAILED: 5007,        // 数据备份失败
  DATA_RESTORE_FAILED: 5008,       // 数据恢复失败
  DATA_MIGRATION_FAILED: 5009,     // 数据迁移失败
  DATA_SYNC_FAILED: 5010,          // 数据同步失败
  DATA_EXPORT_FAILED: 5011,        // 数据导出失败
  DATA_IMPORT_FAILED: 5012,        // 数据导入失败
  DATA_FORMAT_INVALID: 5013,       // 数据格式无效
  DATA_ENCODING_ERROR: 5014,       // 数据编码错误
  DATA_CORRUPTION_DETECTED: 5015,  // 检测到数据损坏

  // ========== 网络通信错误码 (6000-6999) ==========
  NETWORK_CONNECTION_FAILED: 6001, // 网络连接失败
  NETWORK_TIMEOUT: 6002,           // 网络超时
  NETWORK_UNSTABLE: 6003,          // 网络不稳定
  DNS_RESOLUTION_FAILED: 6004,     // DNS解析失败
  PROXY_ERROR: 6005,               // 代理错误
  SSL_CERTIFICATE_ERROR: 6006,     // SSL证书错误
  HTTP_REQUEST_FAILED: 6007,       // HTTP请求失败
  API_RATE_LIMIT_EXCEEDED: 6008,   // API调用频率限制
  WEBSOCKET_CONNECTION_FAILED: 6009, // WebSocket连接失败
  PROTOCOL_ERROR: 6010,            // 协议错误
  CONNECTION_RESET: 6011,          // 连接重置
  HOST_UNREACHABLE: 6012,          // 主机不可达
  SERVICE_DISCOVERY_FAILED: 6013,  // 服务发现失败
  LOAD_BALANCER_ERROR: 6014,       // 负载均衡器错误
  CDN_ERROR: 6015,                 // CDN错误

  // ========== 系统配置错误码 (7000-7999) ==========
  CONFIG_MISSING: 7001,            // 配置缺失
  CONFIG_INVALID: 7002,            // 配置无效
  ENVIRONMENT_ERROR: 7003,         // 环境错误
  DEPENDENCY_MISSING: 7004,        // 依赖缺失
  VERSION_INCOMPATIBLE: 7005,      // 版本不兼容
  LICENSE_EXPIRED: 7006,           // 许可证已过期
  RESOURCE_EXHAUSTED: 7007,        // 资源耗尽
  MEMORY_OVERFLOW: 7008,           // 内存溢出
  DISK_SPACE_INSUFFICIENT: 7009,   // 磁盘空间不足
  CPU_OVERLOAD: 7010,              // CPU过载
  THREAD_POOL_EXHAUSTED: 7011,     // 线程池耗尽
  CACHE_ERROR: 7012,               // 缓存错误
  QUEUE_OVERFLOW: 7013,            // 队列溢出
  SCHEDULER_ERROR: 7014,           // 调度器错误
  MONITORING_FAILED: 7015,         // 监控失败

  // ========== 第三方服务错误码 (8000-8999) ==========
  THIRD_PARTY_SERVICE_UNAVAILABLE: 8001, // 第三方服务不可用
  PAYMENT_GATEWAY_ERROR: 8002,     // 支付网关错误
  SMS_SERVICE_FAILED: 8003,        // 短信服务失败
  EMAIL_SERVICE_FAILED: 8004,      // 邮件服务失败
  MAP_SERVICE_ERROR: 8005,         // 地图服务错误
  WEATHER_SERVICE_ERROR: 8006,     // 天气服务错误
  LOGISTICS_SERVICE_ERROR: 8007,   // 物流服务错误
  PAYMENT_FAILED: 8008,            // 支付失败
  REFUND_FAILED: 8009,             // 退款失败
  BANK_SERVICE_ERROR: 8010,        // 银行服务错误
  INSURANCE_SERVICE_ERROR: 8011,   // 保险服务错误
  OCR_SERVICE_FAILED: 8012,        // OCR服务失败
  AI_SERVICE_ERROR: 8013,          // AI服务错误
  NOTIFICATION_FAILED: 8014,       // 通知发送失败
  INTEGRATION_ERROR: 8015,         // 集成错误

  // ========== 未知错误码 (9000-9999) ==========
  UNKNOWN_ERROR: 9999              // 未知错误
};

/**
 * 错误消息映射表
 */
const ERROR_MESSAGES = {
  // 通用错误消息
  [ERROR_CODES.SUCCESS]: '操作成功',
  [ERROR_CODES.BAD_REQUEST]: '请求参数错误',
  [ERROR_CODES.UNAUTHORIZED]: '未授权访问',
  [ERROR_CODES.FORBIDDEN]: '禁止访问',
  [ERROR_CODES.NOT_FOUND]: '资源不存在',
  [ERROR_CODES.METHOD_NOT_ALLOWED]: '请求方法不允许',
  [ERROR_CODES.REQUEST_TIMEOUT]: '请求超时',
  [ERROR_CODES.CONFLICT]: '资源冲突',
  [ERROR_CODES.UNPROCESSABLE_ENTITY]: '请求格式错误',
  [ERROR_CODES.TOO_MANY_REQUESTS]: '请求过于频繁',
  [ERROR_CODES.INTERNAL_SERVER_ERROR]: '服务器内部错误',
  [ERROR_CODES.BAD_GATEWAY]: '网关错误',
  [ERROR_CODES.SERVICE_UNAVAILABLE]: '服务不可用',
  [ERROR_CODES.GATEWAY_TIMEOUT]: '网关超时',

  // 用户认证错误消息
  [ERROR_CODES.USER_NOT_FOUND]: '用户不存在',
  [ERROR_CODES.INVALID_PASSWORD]: '密码错误',
  [ERROR_CODES.ACCOUNT_DISABLED]: '账号已被禁用',
  [ERROR_CODES.ACCOUNT_LOCKED]: '账号已被锁定',
  [ERROR_CODES.TOKEN_EXPIRED]: '登录已过期',
  [ERROR_CODES.INSUFFICIENT_PERMISSIONS]: '权限不足',
  [ERROR_CODES.INVALID_TOKEN]: '无效的令牌',
  [ERROR_CODES.TOKEN_MISSING]: '缺少令牌',
  [ERROR_CODES.SESSION_EXPIRED]: '会话已过期',
  [ERROR_CODES.LOGIN_REQUIRED]: '需要登录',
  [ERROR_CODES.MULTI_LOGIN_DETECTED]: '检测到多地登录',
  [ERROR_CODES.PASSWORD_WEAK]: '密码强度不够',
  [ERROR_CODES.ACCOUNT_NOT_ACTIVATED]: '账号未激活',
  [ERROR_CODES.VERIFICATION_CODE_INVALID]: '验证码无效',
  [ERROR_CODES.VERIFICATION_CODE_EXPIRED]: '验证码已过期',

  // 订单管理错误消息
  [ERROR_CODES.ORDER_NOT_FOUND]: '订单不存在',
  [ERROR_CODES.ORDER_STATUS_INVALID]: '订单状态不允许操作',
  [ERROR_CODES.ORDER_ALREADY_EXISTS]: '订单已存在',
  [ERROR_CODES.ORDER_INFO_INCOMPLETE]: '订单信息不完整',
  [ERROR_CODES.ORDER_AMOUNT_INVALID]: '订单金额错误',
  [ERROR_CODES.ORDER_EXPIRED]: '订单已过期',
  [ERROR_CODES.ORDER_CANCELLED]: '订单已取消',
  [ERROR_CODES.ORDER_PROCESSING]: '订单正在处理中',
  [ERROR_CODES.ORDER_DELIVERY_FAILED]: '订单配送失败',
  [ERROR_CODES.ORDER_PAYMENT_FAILED]: '订单支付失败',
  [ERROR_CODES.ORDER_REFUND_FAILED]: '订单退款失败',
  [ERROR_CODES.ORDER_MODIFY_FORBIDDEN]: '订单不允许修改',
  [ERROR_CODES.ORDER_DELETE_FORBIDDEN]: '订单不允许删除',
  [ERROR_CODES.ORDER_ASSIGN_FAILED]: '订单分配失败',
  [ERROR_CODES.ORDER_ROUTE_INVALID]: '订单路线无效',

  // 客户管理错误消息
  [ERROR_CODES.CUSTOMER_NOT_FOUND]: '客户不存在',
  [ERROR_CODES.CUSTOMER_INFO_INCOMPLETE]: '客户信息不完整',
  [ERROR_CODES.CUSTOMER_DISABLED]: '客户已被禁用',
  [ERROR_CODES.CUSTOMER_CREDIT_INSUFFICIENT]: '客户信用额度不足',
  [ERROR_CODES.CUSTOMER_ALREADY_EXISTS]: '客户已存在',
  [ERROR_CODES.CUSTOMER_TYPE_INVALID]: '客户类型无效',
  [ERROR_CODES.CUSTOMER_STATUS_INVALID]: '客户状态无效',
  [ERROR_CODES.CUSTOMER_DELETE_FORBIDDEN]: '客户不允许删除',
  [ERROR_CODES.CUSTOMER_MODIFY_FORBIDDEN]: '客户不允许修改',
  [ERROR_CODES.CUSTOMER_BLACKLISTED]: '客户已被拉黑',
  [ERROR_CODES.CUSTOMER_CONTACT_INVALID]: '客户联系方式无效',
  [ERROR_CODES.CUSTOMER_ADDRESS_INVALID]: '客户地址无效',
  [ERROR_CODES.CUSTOMER_COMPANY_INVALID]: '客户公司信息无效',
  [ERROR_CODES.CUSTOMER_LEVEL_INVALID]: '客户等级无效',
  [ERROR_CODES.CUSTOMER_REGION_RESTRICTED]: '客户地区受限',

  // 文件处理错误消息
  [ERROR_CODES.FILE_UPLOAD_FAILED]: '文件上传失败',
  [ERROR_CODES.FILE_TYPE_NOT_SUPPORTED]: '文件格式不支持',
  [ERROR_CODES.FILE_SIZE_EXCEEDED]: '文件大小超限',
  [ERROR_CODES.FILE_NOT_FOUND]: '文件不存在',
  [ERROR_CODES.FILE_CORRUPTED]: '文件已损坏',
  [ERROR_CODES.FILE_ACCESS_DENIED]: '文件访问被拒绝',
  [ERROR_CODES.FILE_STORAGE_FULL]: '存储空间已满',
  [ERROR_CODES.FILE_NAME_INVALID]: '文件名无效',
  [ERROR_CODES.FILE_DOWNLOAD_FAILED]: '文件下载失败',
  [ERROR_CODES.FILE_PROCESSING_FAILED]: '文件处理失败',
  [ERROR_CODES.IMAGE_FORMAT_INVALID]: '图片格式无效',
  [ERROR_CODES.IMAGE_SIZE_INVALID]: '图片尺寸无效',
  [ERROR_CODES.DOCUMENT_PARSE_FAILED]: '文档解析失败',
  [ERROR_CODES.ATTACHMENT_MISSING]: '附件缺失',
  [ERROR_CODES.MEDIA_ENCODING_FAILED]: '媒体编码失败',

  // 数据处理错误消息
  [ERROR_CODES.DATABASE_CONNECTION_FAILED]: '数据库连接失败',
  [ERROR_CODES.DATA_VALIDATION_FAILED]: '数据验证失败',
  [ERROR_CODES.DATA_DUPLICATE]: '数据重复',
  [ERROR_CODES.DATA_NOT_FOUND]: '数据不存在',
  [ERROR_CODES.DATA_CONSTRAINT_VIOLATION]: '数据约束违反',
  [ERROR_CODES.DATA_TRANSACTION_FAILED]: '数据事务失败',
  [ERROR_CODES.DATA_BACKUP_FAILED]: '数据备份失败',
  [ERROR_CODES.DATA_RESTORE_FAILED]: '数据恢复失败',
  [ERROR_CODES.DATA_MIGRATION_FAILED]: '数据迁移失败',
  [ERROR_CODES.DATA_SYNC_FAILED]: '数据同步失败',
  [ERROR_CODES.DATA_EXPORT_FAILED]: '数据导出失败',
  [ERROR_CODES.DATA_IMPORT_FAILED]: '数据导入失败',
  [ERROR_CODES.DATA_FORMAT_INVALID]: '数据格式无效',
  [ERROR_CODES.DATA_ENCODING_ERROR]: '数据编码错误',
  [ERROR_CODES.DATA_CORRUPTION_DETECTED]: '检测到数据损坏',

  // 网络通信错误消息
  [ERROR_CODES.NETWORK_CONNECTION_FAILED]: '网络连接失败',
  [ERROR_CODES.NETWORK_TIMEOUT]: '网络超时',
  [ERROR_CODES.NETWORK_UNSTABLE]: '网络不稳定',
  [ERROR_CODES.DNS_RESOLUTION_FAILED]: 'DNS解析失败',
  [ERROR_CODES.PROXY_ERROR]: '代理错误',
  [ERROR_CODES.SSL_CERTIFICATE_ERROR]: 'SSL证书错误',
  [ERROR_CODES.HTTP_REQUEST_FAILED]: 'HTTP请求失败',
  [ERROR_CODES.API_RATE_LIMIT_EXCEEDED]: 'API调用频率限制',
  [ERROR_CODES.WEBSOCKET_CONNECTION_FAILED]: 'WebSocket连接失败',
  [ERROR_CODES.PROTOCOL_ERROR]: '协议错误',
  [ERROR_CODES.CONNECTION_RESET]: '连接重置',
  [ERROR_CODES.HOST_UNREACHABLE]: '主机不可达',
  [ERROR_CODES.SERVICE_DISCOVERY_FAILED]: '服务发现失败',
  [ERROR_CODES.LOAD_BALANCER_ERROR]: '负载均衡器错误',
  [ERROR_CODES.CDN_ERROR]: 'CDN错误',

  // 系统配置错误消息
  [ERROR_CODES.CONFIG_MISSING]: '配置缺失',
  [ERROR_CODES.CONFIG_INVALID]: '配置无效',
  [ERROR_CODES.ENVIRONMENT_ERROR]: '环境错误',
  [ERROR_CODES.DEPENDENCY_MISSING]: '依赖缺失',
  [ERROR_CODES.VERSION_INCOMPATIBLE]: '版本不兼容',
  [ERROR_CODES.LICENSE_EXPIRED]: '许可证已过期',
  [ERROR_CODES.RESOURCE_EXHAUSTED]: '资源耗尽',
  [ERROR_CODES.MEMORY_OVERFLOW]: '内存溢出',
  [ERROR_CODES.DISK_SPACE_INSUFFICIENT]: '磁盘空间不足',
  [ERROR_CODES.CPU_OVERLOAD]: 'CPU过载',
  [ERROR_CODES.THREAD_POOL_EXHAUSTED]: '线程池耗尽',
  [ERROR_CODES.CACHE_ERROR]: '缓存错误',
  [ERROR_CODES.QUEUE_OVERFLOW]: '队列溢出',
  [ERROR_CODES.SCHEDULER_ERROR]: '调度器错误',
  [ERROR_CODES.MONITORING_FAILED]: '监控失败',

  // 第三方服务错误消息
  [ERROR_CODES.THIRD_PARTY_SERVICE_UNAVAILABLE]: '第三方服务不可用',
  [ERROR_CODES.PAYMENT_GATEWAY_ERROR]: '支付网关错误',
  [ERROR_CODES.SMS_SERVICE_FAILED]: '短信服务失败',
  [ERROR_CODES.EMAIL_SERVICE_FAILED]: '邮件服务失败',
  [ERROR_CODES.MAP_SERVICE_ERROR]: '地图服务错误',
  [ERROR_CODES.WEATHER_SERVICE_ERROR]: '天气服务错误',
  [ERROR_CODES.LOGISTICS_SERVICE_ERROR]: '物流服务错误',
  [ERROR_CODES.PAYMENT_FAILED]: '支付失败',
  [ERROR_CODES.REFUND_FAILED]: '退款失败',
  [ERROR_CODES.BANK_SERVICE_ERROR]: '银行服务错误',
  [ERROR_CODES.INSURANCE_SERVICE_ERROR]: '保险服务错误',
  [ERROR_CODES.OCR_SERVICE_FAILED]: 'OCR服务失败',
  [ERROR_CODES.AI_SERVICE_ERROR]: 'AI服务错误',
  [ERROR_CODES.NOTIFICATION_FAILED]: '通知发送失败',
  [ERROR_CODES.INTEGRATION_ERROR]: '集成错误',

  // 未知错误消息
  [ERROR_CODES.UNKNOWN_ERROR]: '未知错误'
};

/**
 * 错误建议映射表
 */
const ERROR_SUGGESTIONS = {
  // 通用错误建议
  [ERROR_CODES.BAD_REQUEST]: '请检查请求参数是否正确',
  [ERROR_CODES.UNAUTHORIZED]: '请重新登录',
  [ERROR_CODES.FORBIDDEN]: '请联系管理员获取访问权限',
  [ERROR_CODES.NOT_FOUND]: '请检查请求的资源是否存在',
  [ERROR_CODES.REQUEST_TIMEOUT]: '请求超时，请稍后重试',
  [ERROR_CODES.INTERNAL_SERVER_ERROR]: '服务器暂时不可用，请稍后重试',

  // 用户认证错误建议
  [ERROR_CODES.USER_NOT_FOUND]: '请检查用户名是否正确',
  [ERROR_CODES.INVALID_PASSWORD]: '请检查密码是否正确',
  [ERROR_CODES.ACCOUNT_DISABLED]: '账号已被禁用，请联系管理员',
  [ERROR_CODES.ACCOUNT_LOCKED]: '账号已被锁定，请联系管理员',
  [ERROR_CODES.TOKEN_EXPIRED]: '登录已过期，请重新登录',
  [ERROR_CODES.INSUFFICIENT_PERMISSIONS]: '权限不足，请联系管理员',

  // 订单管理错误建议
  [ERROR_CODES.ORDER_NOT_FOUND]: '订单不存在，请检查订单号',
  [ERROR_CODES.ORDER_STATUS_INVALID]: '订单状态不允许此操作',
  [ERROR_CODES.ORDER_INFO_INCOMPLETE]: '请完善订单信息',
  [ERROR_CODES.ORDER_AMOUNT_INVALID]: '订单金额有误，请检查',

  // 客户管理错误建议
  [ERROR_CODES.CUSTOMER_NOT_FOUND]: '客户不存在，请检查客户信息',
  [ERROR_CODES.CUSTOMER_INFO_INCOMPLETE]: '请完善客户信息',
  [ERROR_CODES.CUSTOMER_DISABLED]: '客户已被禁用，请联系管理员',

  // 文件处理错误建议
  [ERROR_CODES.FILE_UPLOAD_FAILED]: '文件上传失败，请重试',
  [ERROR_CODES.FILE_TYPE_NOT_SUPPORTED]: '文件格式不支持，请检查文件类型',
  [ERROR_CODES.FILE_SIZE_EXCEEDED]: '文件大小超限，请选择较小的文件',

  // 网络通信错误建议
  [ERROR_CODES.NETWORK_CONNECTION_FAILED]: '网络连接失败，请检查网络设置',
  [ERROR_CODES.NETWORK_TIMEOUT]: '网络超时，请稍后重试',
  [ERROR_CODES.NETWORK_UNSTABLE]: '网络不稳定，请稍后重试',

  // 默认建议
  [ERROR_CODES.UNKNOWN_ERROR]: '请稍后重试或联系技术支持'
};

/**
 * 错误码管理器类
 */
class ErrorCodeManager {
  
  /**
   * 获取错误消息
   * @param {number} code 错误码
   * @returns {string} 错误消息
   */
  static getMessage(code) {
    return ERROR_MESSAGES[code] || ERROR_MESSAGES[ERROR_CODES.UNKNOWN_ERROR];
  }

  /**
   * 获取错误建议
   * @param {number} code 错误码
   * @returns {string} 错误建议
   */
  static getSuggestion(code) {
    return ERROR_SUGGESTIONS[code] || ERROR_SUGGESTIONS[ERROR_CODES.UNKNOWN_ERROR];
  }

  /**
   * 判断是否是成功码
   * @param {number} code 错误码
   * @returns {boolean} 是否成功
   */
  static isSuccess(code) {
    return code === ERROR_CODES.SUCCESS;
  }

  /**
   * 判断是否是客户端错误
   * @param {number} code 错误码
   * @returns {boolean} 是否客户端错误
   */
  static isClientError(code) {
    return code >= 400 && code < 500;
  }

  /**
   * 判断是否是服务器错误
   * @param {number} code 错误码
   * @returns {boolean} 是否服务器错误
   */
  static isServerError(code) {
    return code >= 500 && code < 600;
  }

  /**
   * 判断是否是业务错误
   * @param {number} code 错误码
   * @returns {boolean} 是否业务错误
   */
  static isBusinessError(code) {
    return code >= 1000 && code < 9000;
  }

  /**
   * 判断是否是网络错误
   * @param {number} code 错误码
   * @returns {boolean} 是否网络错误
   */
  static isNetworkError(code) {
    return code >= 6000 && code < 7000;
  }

  /**
   * 判断是否是权限错误
   * @param {number} code 错误码
   * @returns {boolean} 是否权限错误
   */
  static isPermissionError(code) {
    return code === ERROR_CODES.UNAUTHORIZED || 
           code === ERROR_CODES.FORBIDDEN || 
           code === ERROR_CODES.INSUFFICIENT_PERMISSIONS;
  }

  /**
   * 判断是否是认证错误
   * @param {number} code 错误码
   * @returns {boolean} 是否认证错误
   */
  static isAuthError(code) {
    return code >= 1000 && code < 2000;
  }

  /**
   * 获取错误类型
   * @param {number} code 错误码
   * @returns {string} 错误类型
   */
  static getErrorType(code) {
    if (ErrorCodeManager.isAuthError(code)) return 'auth';
    if (code >= 2000 && code < 3000) return 'order';
    if (code >= 3000 && code < 4000) return 'customer';
    if (code >= 4000 && code < 5000) return 'file';
    if (code >= 5000 && code < 6000) return 'data';
    if (code >= 6000 && code < 7000) return 'network';
    if (code >= 7000 && code < 8000) return 'system';
    if (code >= 8000 && code < 9000) return 'third_party';
    if (ErrorCodeManager.isClientError(code)) return 'client';
    if (ErrorCodeManager.isServerError(code)) return 'server';
    return 'unknown';
  }

  /**
   * 获取错误级别
   * @param {number} code 错误码
   * @returns {string} 错误级别
   */
  static getErrorLevel(code) {
    if (ErrorCodeManager.isSuccess(code)) return 'success';
    if (ErrorCodeManager.isClientError(code)) return 'warning';
    if (ErrorCodeManager.isServerError(code)) return 'error';
    if (ErrorCodeManager.isNetworkError(code)) return 'error';
    if (ErrorCodeManager.isPermissionError(code)) return 'warning';
    return 'error';
  }

  /**
   * 创建标准化错误对象
   * @param {number} code 错误码
   * @param {string} customMessage 自定义消息
   * @param {*} details 错误详情
   * @returns {Object} 标准化错误对象
   */
  static createError(code, customMessage = null, details = null) {
    return {
      code: code,
      message: customMessage || ErrorCodeManager.getMessage(code),
      type: ErrorCodeManager.getErrorType(code),
      level: ErrorCodeManager.getErrorLevel(code),
      suggestion: ErrorCodeManager.getSuggestion(code),
      details: details,
      timestamp: Date.now(),
      isSuccess: ErrorCodeManager.isSuccess(code),
      isClientError: ErrorCodeManager.isClientError(code),
      isServerError: ErrorCodeManager.isServerError(code),
      isBusinessError: ErrorCodeManager.isBusinessError(code),
      isNetworkError: ErrorCodeManager.isNetworkError(code),
      isPermissionError: ErrorCodeManager.isPermissionError(code),
      isAuthError: ErrorCodeManager.isAuthError(code)
    };
  }

  /**
   * 从后端错误码映射到前端错误码
   * @param {number} backendCode 后端错误码
   * @returns {number} 前端错误码
   */
  static mapBackendCode(backendCode) {
    // 后端错误码映射规则
    const codeMapping = {
      // HTTP状态码直接映射
      200: ERROR_CODES.SUCCESS,
      400: ERROR_CODES.BAD_REQUEST,
      401: ERROR_CODES.UNAUTHORIZED,
      403: ERROR_CODES.FORBIDDEN,
      404: ERROR_CODES.NOT_FOUND,
      405: ERROR_CODES.METHOD_NOT_ALLOWED,
      408: ERROR_CODES.REQUEST_TIMEOUT,
      409: ERROR_CODES.CONFLICT,
      422: ERROR_CODES.UNPROCESSABLE_ENTITY,
      429: ERROR_CODES.TOO_MANY_REQUESTS,
      500: ERROR_CODES.INTERNAL_SERVER_ERROR,
      502: ERROR_CODES.BAD_GATEWAY,
      503: ERROR_CODES.SERVICE_UNAVAILABLE,
      504: ERROR_CODES.GATEWAY_TIMEOUT,
      
      // 后端业务错误码映射
      "0": ERROR_CODES.SUCCESS,
      "-1": ERROR_CODES.INTERNAL_SERVER_ERROR,
      "1001": ERROR_CODES.USER_NOT_FOUND,
      "1002": ERROR_CODES.INVALID_PASSWORD,
      "1003": ERROR_CODES.ACCOUNT_DISABLED,
      "1004": ERROR_CODES.ACCOUNT_LOCKED,
      "1005": ERROR_CODES.TOKEN_EXPIRED,
      "1006": ERROR_CODES.INSUFFICIENT_PERMISSIONS
    };

    return codeMapping[backendCode] || ERROR_CODES.UNKNOWN_ERROR;
  }

  /**
   * 获取所有错误码
   * @returns {Object} 错误码对象
   */
  static getAllCodes() {
    return ERROR_CODES;
  }

  /**
   * 获取所有错误消息
   * @returns {Object} 错误消息对象
   */
  static getAllMessages() {
    return ERROR_MESSAGES;
  }

  /**
   * 获取所有错误建议
   * @returns {Object} 错误建议对象
   */
  static getAllSuggestions() {
    return ERROR_SUGGESTIONS;
  }
}

module.exports = {
  ERROR_CODES,
  ERROR_MESSAGES,
  ERROR_SUGGESTIONS,
  ErrorCodeManager
};