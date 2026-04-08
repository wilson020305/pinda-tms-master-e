// components/empty-state/empty-state.js

Component({
  /**
   * 组件的属性列表
   */
  properties: {
    icon: {
      type: String,
      value: '/images/empty-default.png'
    },
    text: {
      type: String,
      value: '暂无数据'
    },
    desc: {
      type: String,
      value: ''
    },
    actionText: {
      type: String,
      value: ''
    }
  },

  /**
   * 组件的初始数据
   */
  data: {

  },

  /**
   * 组件的方法列表
   */
  methods: {
    onAction() {
      this.triggerEvent('action');
    }
  }
})
