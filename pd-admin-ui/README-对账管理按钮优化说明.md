# 对账管理页面操作按钮优化说明

## 问题描述
原对账管理页面的操作列中，三个按钮（查看、确认对账、驳回）大小不一致，特别是"确认对账"按钮因为文字较长导致宽度突兀，影响页面美观性。

## 解决方案
重新设计操作按钮布局和样式，确保所有行都显示三个按钮，但根据状态将不需要的按钮变成灰色，保持布局一致性和美观。

## 具体改进

### 1. 按钮布局统一
- 所有行都显示三个按钮：查看、确认、驳回
- 按钮大小完全一致，避免突兀感
- 使用 `min-width: 60px` 确保按钮宽度统一

### 2. 状态响应式样式
- **查看按钮**：始终显示，始终可用
- **确认按钮**：
  - 状态为"待对账"时：绿色，可点击
  - 其他状态时：灰色，禁用状态
- **驳回按钮**：
  - 状态为"待对账"时：红色，可点击
  - 其他状态时：灰色，禁用状态

### 3. 视觉效果优化
- 统一的按钮尺寸：`height: 28px`
- 统一的圆角：`border-radius: 4px`
- 平滑的悬停动画：`transform: translateY(-1px)`
- 禁用状态样式：
  - 背景色：`#e0e0e0`
  - 文字色：`#909399`
  - 透明度：`0.7`
  - 鼠标样式：`cursor: not-allowed`

### 4. 交互体验提升
- 添加 `title` 属性提供按钮说明
- 禁用状态下的按钮不响应点击事件
- 悬停效果在禁用状态下被禁用

## 技术实现

### HTML结构
```vue
<div class="operation-buttons">
  <!-- 查看按钮 - 始终显示 -->
  <el-button class="operation-btn view-btn">查看</el-button>
  
  <!-- 确认按钮 - 根据状态显示不同样式 -->
  <el-button 
    :type="scope.row.status === '待对账' ? 'success' : 'info'"
    :class="{ 'disabled-btn': scope.row.status !== '待对账' }"
    :disabled="scope.row.status !== '待对账'"
  >确认</el-button>
  
  <!-- 驳回按钮 - 根据状态显示不同样式 -->
  <el-button 
    :type="scope.row.status === '待对账' ? 'danger' : 'info'"
    :class="{ 'disabled-btn': scope.row.status !== '待对账' }"
    :disabled="scope.row.status !== '待对账'"
  >驳回</el-button>
</div>
```

### CSS样式
```scss
.operation-buttons {
  display: flex;
  gap: 8px;
  justify-content: center;
  align-items: center;
  
  .operation-btn {
    min-width: 60px;
    height: 28px;
    padding: 0 12px;
    font-size: 12px;
    border-radius: 4px;
    transition: all 0.3s ease;
    
    &.disabled-btn {
      background-color: #e0e0e0;
      border-color: #e0e0e0;
      color: #909399;
      cursor: not-allowed;
      opacity: 0.7;
    }
  }
}
```

## 效果预览
- **待对账状态**：三个按钮分别为灰色（查看）、绿色（确认）、红色（驳回）
- **已对账状态**：三个按钮都为灰色，确认和驳回按钮禁用
- **对账异常状态**：三个按钮都为灰色，确认和驳回按钮禁用

## 优势
1. **视觉一致性**：所有行按钮布局完全一致
2. **用户体验**：清晰的状态反馈，用户一目了然
3. **美观性**：统一的按钮尺寸，消除突兀感
4. **可维护性**：代码结构清晰，易于后续维护和扩展

## 文件修改
- `src/views/billing/Reconciliation.vue`：操作列模板和样式
