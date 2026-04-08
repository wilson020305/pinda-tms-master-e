import { ROLE_CODES } from '@/config/roles'

export const PERMISSIONS = {
  // 计费管理模块权限
  BILLING: {
    CALCULATION: 'billing:calculation:view',      // 费用计算查看权限
    RECONCILIATION: 'billing:reconciliation:view', // 对账管理查看权限
    PAYABLE: 'billing:payable:view',              // 应付账款查看权限
    PAYABLE_APPROVAL: 'billing:payable:approval', // 付款审批权限
    PAYABLE_CREATE: 'billing:payable:create',     // 应付账款创建权限
    PAYABLE_UPDATE: 'billing:payable:update',     // 应付账款更新权限
    PAYABLE_DELETE: 'billing:payable:delete',     // 应付账款删除权限
  },
  
  // 订单管理模块权限
  ORDER: {
    VIEW: 'order:view',                           // 订单查看权限
    CREATE: 'order:create',                       // 订单创建权限
    UPDATE: 'order:update',                       // 订单更新权限
    DELETE: 'order:delete',                       // 订单删除权限
    ASSIGN: 'order:assign',                       
    DISPATCH_CONFIRM: 'order:dispatch:confirm',   
    RECEIPT_REGISTER: 'order:receipt:register',   
    FREIGHT_INPUT: 'order:freight:input'          
  },
  
  // 客户管理模块权限
  CUSTOMER: {
    VIEW: 'customer:view',                        // 客户查看权限
    CREATE: 'customer:create',                    // 客户创建权限
    UPDATE: 'customer:update',                    // 客户更新权限
    DELETE: 'customer:delete',                    // 客户删除权限
    REVIEW_SUBMIT: 'customer:review:submit',
    REVIEW_APPROVE: 'customer:review:approve'
  },
  
  // 运输管理模块权限
  TRANSPORT: {
    DISPATCH: 'transport:dispatch:view',          // 调度管理查看权限
    TRACKING: 'transport:tracking:view',          // 在途跟踪查看权限
    GEOFENCE: 'transport:geofence:view',          // 地理围栏查看权限
    EXCEPTION_HANDLE: 'transport:exception:handle'
  },
  PRICING: {
    RATE_MANAGE: 'pricing:rate:manage',
    CARGO_TEMPLATE_MANAGE: 'pricing:cargo:template:manage'
  },
  REPORT: {
    VIEW: 'report:view',
    EXPORT: 'report:export'
  },
  WAYBILL: {
    VIEW: 'waybill:view',
    PRINT: 'waybill:print'
  },
  
  // 货物主数据模块权限
  CARGO: {
    VIEW: 'cargo:view',                           // 货物查看权限
    CREATE: 'cargo:create',                       // 货物创建权限
    UPDATE: 'cargo:update',                       // 货物更新权限
    DELETE: 'cargo:delete',                       // 货物删除权限
    CATEGORY_VIEW: 'cargo:category:view',         // 货物分类查看权限
    CATEGORY_MANAGE: 'cargo:category:manage',     // 货物分类管理权限
  },
  
  // 系统管理模块权限
  SYSTEM: {
    USER: 'system:user:manage',
    ROLE: 'system:role:manage',
    PERMISSION: 'system:permission:manage',
    DICT: 'system:dict:manage',
    PARAM: 'system:param:manage',
    LOG: 'system:log:view',
    DATA_FIX: 'system:data:fix'
  }
}

// 默认权限列表（用于开发测试）
export const DEFAULT_PERMISSIONS = [
  // 计费管理权限
  PERMISSIONS.BILLING.CALCULATION,
  PERMISSIONS.BILLING.RECONCILIATION,
  PERMISSIONS.BILLING.PAYABLE,
  PERMISSIONS.BILLING.PAYABLE_APPROVAL,
  PERMISSIONS.BILLING.PAYABLE_CREATE,
  PERMISSIONS.BILLING.PAYABLE_UPDATE,
  PERMISSIONS.BILLING.PAYABLE_DELETE,
  
  // 订单管理权限
  PERMISSIONS.ORDER.VIEW,
  PERMISSIONS.ORDER.CREATE,
  PERMISSIONS.ORDER.UPDATE,
  PERMISSIONS.ORDER.DELETE,
  PERMISSIONS.ORDER.ASSIGN,
  PERMISSIONS.ORDER.DISPATCH_CONFIRM,
  PERMISSIONS.ORDER.RECEIPT_REGISTER,
  PERMISSIONS.ORDER.FREIGHT_INPUT,
  
  // 客户管理权限
  PERMISSIONS.CUSTOMER.VIEW,
  PERMISSIONS.CUSTOMER.CREATE,
  PERMISSIONS.CUSTOMER.UPDATE,
  PERMISSIONS.CUSTOMER.DELETE,
  PERMISSIONS.CUSTOMER.REVIEW_SUBMIT,
  PERMISSIONS.CUSTOMER.REVIEW_APPROVE,
  
  // 运输管理权限
  PERMISSIONS.TRANSPORT.DISPATCH,
  PERMISSIONS.TRANSPORT.TRACKING,
  PERMISSIONS.TRANSPORT.GEOFENCE,
  PERMISSIONS.TRANSPORT.EXCEPTION_HANDLE,
  
  PERMISSIONS.PRICING.RATE_MANAGE,
  PERMISSIONS.PRICING.CARGO_TEMPLATE_MANAGE,
  
  PERMISSIONS.REPORT.VIEW,
  PERMISSIONS.REPORT.EXPORT,

  PERMISSIONS.WAYBILL.VIEW,
  PERMISSIONS.WAYBILL.PRINT,
  
  // 货物主数据权限
  PERMISSIONS.CARGO.VIEW,
  PERMISSIONS.CARGO.CREATE,
  PERMISSIONS.CARGO.UPDATE,
  PERMISSIONS.CARGO.DELETE,
  PERMISSIONS.CARGO.CATEGORY_VIEW,
  PERMISSIONS.CARGO.CATEGORY_MANAGE,
  
  // 系统管理权限
  PERMISSIONS.SYSTEM.USER,
  PERMISSIONS.SYSTEM.ROLE,
  PERMISSIONS.SYSTEM.PERMISSION,
  PERMISSIONS.SYSTEM.DICT,
  PERMISSIONS.SYSTEM.PARAM,
  PERMISSIONS.SYSTEM.LOG,
  PERMISSIONS.SYSTEM.DATA_FIX
]

export const FEATURE_PERMISSION_MAP = {
  ORDER_ENTRY_EDIT: [
    PERMISSIONS.ORDER.VIEW,
    PERMISSIONS.ORDER.CREATE,
    PERMISSIONS.ORDER.UPDATE
  ],
  VEHICLE_DRIVER_ASSIGN: [
    PERMISSIONS.ORDER.ASSIGN,
    PERMISSIONS.TRANSPORT.DISPATCH
  ],
  DEPARTURE_RECEIPT_REGISTER: [
    PERMISSIONS.ORDER.DISPATCH_CONFIRM,
    PERMISSIONS.ORDER.RECEIPT_REGISTER
  ],
  BASE_FREIGHT_INPUT: [
    PERMISSIONS.ORDER.FREIGHT_INPUT,
    PERMISSIONS.BILLING.CALCULATION
  ],
  CUSTOMER_FINAL_REVIEW: [
    PERMISSIONS.CUSTOMER.REVIEW_APPROVE
  ],
  PRICING_RATE_MANAGE: [
    PERMISSIONS.PRICING.RATE_MANAGE
  ],
  CARGO_TEMPLATE_MANAGE: [
    PERMISSIONS.PRICING.CARGO_TEMPLATE_MANAGE,
    PERMISSIONS.CARGO.CATEGORY_MANAGE
  ],
  COMPLEX_DISPATCH: [
    PERMISSIONS.TRANSPORT.DISPATCH,
    PERMISSIONS.TRANSPORT.GEOFENCE
  ],
  EXCEPTION_ARBITRATION: [
    PERMISSIONS.TRANSPORT.EXCEPTION_HANDLE
  ],
  OPERATION_REPORT: [
    PERMISSIONS.REPORT.VIEW,
    PERMISSIONS.REPORT.EXPORT
  ]
}

export const ROLE_PERMISSIONS = {
  [ROLE_CODES.ROLE_FLEET_DISPATCHER]: [
    PERMISSIONS.ORDER.VIEW,
    PERMISSIONS.ORDER.CREATE,
    PERMISSIONS.ORDER.UPDATE,
    PERMISSIONS.ORDER.ASSIGN,
    PERMISSIONS.ORDER.DISPATCH_CONFIRM,
    PERMISSIONS.ORDER.RECEIPT_REGISTER,
    PERMISSIONS.TRANSPORT.DISPATCH,
    PERMISSIONS.TRANSPORT.TRACKING,
    PERMISSIONS.TRANSPORT.GEOFENCE,
    PERMISSIONS.TRANSPORT.EXCEPTION_HANDLE,
    PERMISSIONS.WAYBILL.VIEW,
    PERMISSIONS.WAYBILL.PRINT
  ].filter(Boolean),
  [ROLE_CODES.ROLE_RECON_SETTLEMENT]: [
    PERMISSIONS.BILLING.CALCULATION,
    PERMISSIONS.BILLING.RECONCILIATION,
    PERMISSIONS.BILLING.PAYABLE,
    PERMISSIONS.BILLING.PAYABLE_APPROVAL,
    PERMISSIONS.BILLING.PAYABLE_CREATE,
    PERMISSIONS.BILLING.PAYABLE_UPDATE,
    PERMISSIONS.BILLING.PAYABLE_DELETE,
    PERMISSIONS.WAYBILL.VIEW
  ].filter(Boolean),
  [ROLE_CODES.ROLE_CUSTOMER_PARTNER_OPS]: [
    PERMISSIONS.CUSTOMER.VIEW,
    PERMISSIONS.CUSTOMER.CREATE,
    PERMISSIONS.CUSTOMER.UPDATE,
    PERMISSIONS.CUSTOMER.DELETE,
    PERMISSIONS.CUSTOMER.REVIEW_SUBMIT,
    PERMISSIONS.CUSTOMER.REVIEW_APPROVE
  ].filter(Boolean),
  [ROLE_CODES.ROLE_MASTERDATA_ADMIN]: [
    PERMISSIONS.PRICING.RATE_MANAGE,
    PERMISSIONS.PRICING.CARGO_TEMPLATE_MANAGE,
    PERMISSIONS.CARGO.VIEW,
    PERMISSIONS.CARGO.CREATE,
    PERMISSIONS.CARGO.UPDATE,
    PERMISSIONS.CARGO.DELETE,
    PERMISSIONS.CARGO.CATEGORY_VIEW,
    PERMISSIONS.CARGO.CATEGORY_MANAGE
  ].filter(Boolean),
  [ROLE_CODES.ROLE_OPS_ANALYST]: [
    PERMISSIONS.REPORT.VIEW,
    PERMISSIONS.REPORT.EXPORT,
    PERMISSIONS.WAYBILL.VIEW
  ].filter(Boolean),
  [ROLE_CODES.ROLE_IAM_ADMIN]: [
    PERMISSIONS.SYSTEM.USER,
    PERMISSIONS.SYSTEM.ROLE,
    PERMISSIONS.SYSTEM.PERMISSION,
    PERMISSIONS.SYSTEM.LOG
  ].filter(Boolean),
  [ROLE_CODES.ROLE_PLATFORM_SUPER_ADMIN]: DEFAULT_PERMISSIONS,
  [ROLE_CODES.ROLE_OPS]: [
    PERMISSIONS.ORDER.VIEW,
    PERMISSIONS.ORDER.CREATE,
    PERMISSIONS.ORDER.UPDATE,
    PERMISSIONS.ORDER.ASSIGN,
    PERMISSIONS.ORDER.DISPATCH_CONFIRM,
    PERMISSIONS.ORDER.RECEIPT_REGISTER,
    PERMISSIONS.TRANSPORT.DISPATCH,
    PERMISSIONS.TRANSPORT.TRACKING,
    PERMISSIONS.TRANSPORT.GEOFENCE,
    PERMISSIONS.TRANSPORT.EXCEPTION_HANDLE,
    PERMISSIONS.WAYBILL.VIEW,
    PERMISSIONS.WAYBILL.PRINT
  ].filter(Boolean),
  [ROLE_CODES.ROLE_BUSI_ADMIN]: [
    PERMISSIONS.REPORT.VIEW,
    PERMISSIONS.REPORT.EXPORT,
    PERMISSIONS.WAYBILL.VIEW
  ].filter(Boolean),
  [ROLE_CODES.ROLE_SYS_ADMIN]: DEFAULT_PERMISSIONS,
  [ROLE_CODES.ROLE_CUSTOMER]: [
    PERMISSIONS.ORDER.VIEW,
    PERMISSIONS.ORDER.CREATE,
    PERMISSIONS.ORDER.UPDATE,
    PERMISSIONS.TRANSPORT.TRACKING
  ].filter(Boolean)
}

export const getRolePermissions = (role) => {
  return ROLE_PERMISSIONS[role] || ROLE_PERMISSIONS[ROLE_CODES.ROLE_FLEET_DISPATCHER]
}

// 权限检查工具函数
export const hasPermission = (userPermissions, requiredPermission) => {
  if (!userPermissions || !Array.isArray(userPermissions)) {
    return false
  }
  
  // 支持通配符权限
  if (requiredPermission === '*:*:*') {
    return false
  }
  
  return userPermissions.includes(requiredPermission)
}

export const hasAnyPermission = (userPermissions, requiredPermissions) => {
  if (!userPermissions || !Array.isArray(userPermissions)) {
    return false
  }
  
  return requiredPermissions.some(permission => 
    hasPermission(userPermissions, permission)
  )
}

export const hasAllPermissions = (userPermissions, requiredPermissions) => {
  if (!userPermissions || !Array.isArray(userPermissions)) {
    return false
  }
  
  return requiredPermissions.every(permission => 
    hasPermission(userPermissions, permission)
  )
}
