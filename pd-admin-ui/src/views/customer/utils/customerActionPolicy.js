function hasSelection(selectedCount) {
  return Number(selectedCount) > 0
}

function isSingleSelection(selectedCount) {
  return Number(selectedCount) === 1
}

function getSelectionTip(selectedCount, mode) {
  if (mode === 'single') {
    return isSingleSelection(selectedCount) ? '' : '请勾选且仅勾选一条客户记录后再执行操作'
  }
  return hasSelection(selectedCount) ? '' : '请先勾选至少一条客户记录后再执行操作'
}

module.exports = {
  hasSelection,
  isSingleSelection,
  getSelectionTip
}
