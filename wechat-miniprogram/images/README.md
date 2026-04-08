# 图标文件说明

## 需要的PNG图标文件

为了修复微信小程序的tabBar图标问题，您需要创建以下PNG格式的图标文件：

### 1. 首页图标
- `home.png` - 未选中状态的首页图标
- `home-active.png` - 选中状态的首页图标

### 2. 订单图标
- `order.png` - 未选中状态的订单图标
- `order-active.png` - 选中状态的订单图标

### 3. 消息图标
- `message.png` - 未选中状态的消息图标
- `message-active.png` - 选中状态的消息图标

### 4. 个人中心图标
- `profile.png` - 未选中状态的个人中心图标
- `profile-active.png` - 选中状态的个人中心图标

## 图标规格要求

- **尺寸**: 建议使用 40x40px 或 80x80px（支持高分辨率）
- **格式**: PNG格式（支持透明背景）
- **颜色**: 
  - 未选中状态：#999999（灰色）
  - 选中状态：#667eea（主题紫色）

## 获取图标的方法

### 方法1：使用在线图标库
1. 访问 [iconfont.cn](https://www.iconfont.cn/) 或 [iconify.design](https://iconify.design/)
2. 搜索相关图标：home、order、message、profile
3. 下载PNG格式，调整颜色和尺寸

### 方法2：使用设计工具
1. 使用 Figma、Sketch 或 Adobe Illustrator
2. 创建简单的图标设计
3. 导出为PNG格式

### 方法3：转换现有SVG文件
1. 使用在线转换工具如 [convertio.co](https://convertio.co/svg-png/)
2. 将现有的SVG文件转换为PNG
3. 调整尺寸和颜色

## 临时解决方案

如果暂时无法获取图标，可以：

1. **使用纯色方块**：创建简单的彩色方块作为临时图标
2. **使用文字**：在图标位置显示文字（首、单、消、我）
3. **移除tabBar**：暂时不使用底部导航栏

## 恢复tabBar配置

获取到PNG图标后，在 `app.json` 中添加以下配置：

```json
"tabBar": {
  "color": "#999999",
  "selectedColor": "#667eea",
  "backgroundColor": "#ffffff",
  "borderStyle": "black",
  "list": [
    {
      "pagePath": "pages/index/index",
      "text": "首页",
      "iconPath": "images/home.png",
      "selectedIconPath": "images/home-active.png"
    },
    {
      "pagePath": "pages/order/order-list",
      "text": "订单",
      "iconPath": "images/order.png",
      "selectedIconPath": "images/order-active.png"
    },
    {
      "pagePath": "pages/message/message-center",
      "text": "消息",
      "iconPath": "images/message.png",
      "selectedIconPath": "images/message-active.png"
    },
    {
      "pagePath": "pages/profile/profile",
      "text": "我的",
      "iconPath": "images/profile.png",
      "selectedIconPath": "images/profile-active.png"
    }
  ]
}
```

## 注意事项

1. 确保图标文件路径正确
2. PNG文件大小建议控制在10KB以内
3. 图标设计要简洁明了，在小尺寸下也能清晰识别
4. 选中和未选中状态要有明显的视觉区别
