const db = {
  save (key, value) {
    localStorage.setItem(key, JSON.stringify(value))
  },
  get (key, defaultValue = {}) {
    try {
      const value = localStorage.getItem(key)
      // 检查值是否存在且不是字符串 "undefined" 或 "null"
      if (value === null || value === 'undefined' || value === 'null' || value === '') {
        return defaultValue
      }
      return JSON.parse(value) || defaultValue
    } catch (error) {
      console.warn(`localStorage解析错误 [${key}]:`, error)
      // 如果解析失败，清除这个键并返回默认值
      localStorage.removeItem(key)
      return defaultValue
    }
  },
  remove (key) {
    localStorage.removeItem(key)
  },
  clear () {
    localStorage.clear()
  }
}

export default db
