import db from '@/utils/localstorage'

export function getToken() {
  const token = db.get('ACCESS_TOKEN', '')
  // 检查token是否过长，避免请求头过大
  if (token && token.length > 1000) {
    console.warn('Token过长，截取前1000字符')
    return token.substring(0, 1000)
  }
  return token
}

export function getRefreshToken() {
  const refreshToken = db.get('REFRESH_TOKEN', '')
  // 检查refreshToken是否过长
  if (refreshToken && refreshToken.length > 1000) {
    console.warn('RefreshToken过长，截取前1000字符')
    return refreshToken.substring(0, 1000)
  }
  return refreshToken
}

export function getExpireTime() {
  return db.get('EXPIRE_TIME', 0)
}

// 新增：清理所有认证相关数据
export function clearAuthData() {
  try {
    db.remove('ACCESS_TOKEN')
    db.remove('REFRESH_TOKEN')
    db.remove('EXPIRE_TIME')
    db.remove('USER_INFO')
    db.remove('PERMISSIONS')
    
    // 清理cookie
    document.cookie.split(";").forEach(function(c) { 
      document.cookie = c.replace(/^ +/, "").replace(/=.*/, "=;expires=" + new Date().toUTCString() + ";path=/"); 
    });
    
    // 清理sessionStorage
    sessionStorage.clear()
    
    console.log('认证数据清理完成')
  } catch (error) {
    console.warn('清理认证数据失败:', error)
  }
}

// 新增：检查Token是否有效
export function isTokenValid() {
  const token = getToken()
  const expireTime = getExpireTime()
  
  if (!token || token.length === 0) {
    return false
  }
  
  if (expireTime && expireTime > 0) {
    const now = Date.now()
    if (now >= expireTime) {
      console.warn('Token已过期')
      clearAuthData()
      return false
    }
  }
  
  return true
}
