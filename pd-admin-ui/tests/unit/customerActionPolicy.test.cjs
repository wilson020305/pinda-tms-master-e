const test = require('node:test')
const assert = require('node:assert/strict')
const { hasSelection, isSingleSelection, getSelectionTip } = require('../../src/views/customer/utils/customerActionPolicy')

test('hasSelection 在选中数量大于0时返回 true', () => {
  assert.equal(hasSelection(1), true)
  assert.equal(hasSelection(3), true)
})

test('hasSelection 在未选中或非法值时返回 false', () => {
  assert.equal(hasSelection(0), false)
  assert.equal(hasSelection('0'), false)
  assert.equal(hasSelection(undefined), false)
})

test('isSingleSelection 仅在选中一条时返回 true', () => {
  assert.equal(isSingleSelection(1), true)
  assert.equal(isSingleSelection(2), false)
  assert.equal(isSingleSelection(0), false)
})

test('getSelectionTip 按模式返回提示文案', () => {
  assert.equal(getSelectionTip(0, 'multi'), '请先勾选至少一条客户记录后再执行操作')
  assert.equal(getSelectionTip(2, 'single'), '请勾选且仅勾选一条客户记录后再执行操作')
  assert.equal(getSelectionTip(1, 'single'), '')
  assert.equal(getSelectionTip(2, 'multi'), '')
})
