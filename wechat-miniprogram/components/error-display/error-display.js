// components/error-display/error-display.js

/**
 * 错误显示组件
 * 用于在页面中显示错误信息
 */

// 确保__route__变量存在
if (typeof __route__ === 'undefined') {
  global.__route__ = '';
}

const { ErrorDisplay } = require('../../utils/errorDisplay');

Component({
  /**
   * 组件的属性列表
   */
  properties: {
    // 是否显示错误
    show: {
      type: Boolean,
      value: false
    },
    
    // 错误对象
    error: {
      type: Object,
      value: null
    },
    
    // 错误消息（简化方式）
    message: {
      type: String,
      value: ''
    },
    
    // 错误类型
    type: {
      type: String,
      value: 'error' // error, warning, info
    },
    
    // 显示模式
    mode: {
      type: String,
      value: 'banner' // banner, card, inline
    },
    
    // 是否可关闭
    closable: {
      type: Boolean,
      value: true
    },
    
    // 是否显示图标
    showIcon: {
      type: Boolean,
      value: true
    },
    
    // 是否显示建议
    showSuggestion: {
      type: Boolean,
      value: true
    },
    
    // 是否显示重试按钮
    showRetry: {
      type: Boolean,
      value: false
    },
    
    // 自定义样式类
    customClass: {
      type: String,
      value: ''
    }
  },

  /**
   * 组件的初始数据
   */
  data: {
    internalShow: false,
    displayError: null,
    iconType: 'error',
    iconColor: '#FA5151',
    borderColor: '#FFE6E6',
    backgroundColor: '#FFF2F2'
  },

  /**
   * 组件的方法列表
   */
  methods: {
    /**
     * 初始化组件
     */
    init() {
      this.updateDisplay();
    },
    
    /**
     * 更新显示内容
     */
    updateDisplay() {
      const { show, error, message, type } = this.data;
      
      if (!show && !message && !error) {
        this.setData({ internalShow: false });
        return;
      }
      
      // 标准化错误对象
      let displayError;
      if (error) {
        displayError = ErrorDisplay.standardizeError(error);
      } else if (message) {
        displayError = {
          code: 0,
          message: message,
          type: type,
          level: type === 'error' ? 'error' : 'warning',
          suggestion: ''
        };
      } else {
        return;
      }
      
      // 更新显示样式
      const style = this.getDisplayStyle(displayError);
      
      this.setData({
        internalShow: true,
        displayError: displayError,
        iconType: style.iconType,
        iconColor: style.iconColor,
        borderColor: style.borderColor,
        backgroundColor: style.backgroundColor
      });
    },
    
    /**
     * 获取显示样式
     * @param {Object} error 错误对象
     * @returns {Object} 样式配置
     */
    getDisplayStyle(error) {
      const styles = {
        error: {
          iconType: 'clear',
          iconColor: '#FA5151',
          borderColor: '#FFE6E6',
          backgroundColor: '#FFF2F2'
        },
        warning: {
          iconType: 'info',
          iconColor: '#FA9550',
          borderColor: '#FFEDE6',
          backgroundColor: '#FFF7F0'
        },
        info: {
          iconType: 'info',
          iconColor: '#10AEFF',
          borderColor: '#E6F4FF',
          backgroundColor: '#F0F9FF'
        },
        success: {
          iconType: 'success',
          iconColor: '#1AAD19',
          borderColor: '#E6F7E6',
          backgroundColor: '#F0FFF0'
        }
      };
      
      return styles[error.level] || styles.error;
    },
    
    /**
     * 关闭错误显示
     */
    onClose() {
      this.setData({ internalShow: false });
      
      // 触发关闭事件
      this.triggerEvent('close', {
        error: this.data.displayError
      });
    },
    
    /**
     * 重试操作
     */
    onRetry() {
      // 触发重试事件
      this.triggerEvent('retry', {
        error: this.data.displayError
      });
    },
    
    /**
     * 点击错误内容
     */
    onErrorClick() {
      // 触发点击事件
      this.triggerEvent('click', {
        error: this.data.displayError
      });
    },
    
    /**
     * 显示详情
     */
    showDetails() {
      const error = this.data.displayError;
      if (!error) return;
      
      let content = error.message;
      if (error.suggestion) {
        content += `\n\n建议：${error.suggestion}`;
      }
      if (error.code) {
        content += `\n\n错误代码：${error.code}`;
      }
      
      wx.showModal({
        title: '错误详情',
        content: content,
        showCancel: false,
        confirmText: '确定'
      });
    }
  },

  /**
   * 组件生命周期
   */
  lifetimes: {
    attached() {
      this.init();
    }
  },

  /**
   * 组件所在页面的生命周期
   */
  pageLifetimes: {
    show() {
      // 页面显示时更新显示
      this.updateDisplay();
    }
  },

  /**
   * 数据监听器
   */
  observers: {
    'show, error, message, type': function() {
      this.updateDisplay();
    }
  }
});