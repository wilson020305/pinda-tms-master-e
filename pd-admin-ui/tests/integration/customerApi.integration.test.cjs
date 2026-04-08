const test = require('node:test')
const assert = require('node:assert/strict')

const baseUrl = 'http://localhost:8080/api/customer'

async function request(path, options = {}) {
  const response = await fetch(`${baseUrl}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options
  })
  const data = await response.json()
  return data
}

test('客户接口链路：创建、查询、更新、删除', async () => {
  const suffix = Date.now()
  const phoneTail = String(suffix).slice(-4)
  const created = await request('', {
    method: 'POST',
    body: JSON.stringify({
      customerName: `集成测试客户_${suffix}`,
      phone: `1380000${phoneTail}`,
      email: `it_${suffix}@example.com`
    })
  })
  assert.ok(created)
  assert.ok(created.data && created.data.id)
  const customerId = created.data.id

  const detail = await request(`/${customerId}`)
  assert.ok(detail)
  assert.equal(detail.data.id, customerId)

  const updated = await request(`/${customerId}`, {
    method: 'PUT',
    body: JSON.stringify({
      customerName: `集成测试客户已更新_${suffix}`,
      phone: `1390000${phoneTail}`,
      email: `it_updated_${suffix}@example.com`
    })
  })
  assert.ok(updated)
  assert.equal(updated.data.customerName, `集成测试客户已更新_${suffix}`)

  const deleted = await request(`/${customerId}`, {
    method: 'DELETE'
  })
  assert.ok(deleted)
  assert.ok((deleted.msg || deleted.message || '').includes('删除'))
})
