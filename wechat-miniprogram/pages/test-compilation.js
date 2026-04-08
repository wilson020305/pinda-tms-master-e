// pages/test-compilation.js

Page({
  data: {
    testOptions: [
      { value: 'option1', text: '选项1' },
      { value: 'option2', text: '选项2' },
      { value: 'option3', text: '选项3' }
    ],
    selectedIndex: 0,
    selectedText: '选项1',
    testStatus: '等待测试...'
  },

  onLoad() {
    console.log('编译测试页面加载成功');
    this.setData({
      testStatus: '页面加载成功 ✓'
    });
  },

  onTestChange(e) {
    const index = e.detail.value;
    const option = this.data.testOptions[index];
    
    this.setData({
      selectedIndex: index,
      selectedText: option.text,
      testStatus: `选择器工作正常 ✓`
    });
  },

  runTest() {
    this.setData({
      testStatus: '所有测试通过 ✓'
    });
    
    wx.showToast({
      title: '编译测试成功',
      icon: 'success'
    });
  }
});
