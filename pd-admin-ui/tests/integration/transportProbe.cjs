const fs = require('node:fs')
const path = require('node:path')

const endpoints = [
  'http://localhost:8080/api/anno/dashboard/data',
  'http://localhost:8080/api/transport-api/dispatch?page=1&size=10',
  'http://localhost:8080/api/transport-api/available-orders?page=1&size=10',
  'http://localhost:8080/api/transport-api/available-drivers?page=1&size=10',
  'http://localhost:8080/api/transport-api/available-vehicles?page=1&size=10',
  'http://localhost:8080/api/dispatch-api/orderLocus/point/1',
  'http://localhost:8080/api/geofence-api/geofence/page?page=1&size=10'
]

async function probe(url) {
  const startedAt = Date.now()
  try {
    const response = await fetch(url)
    const text = await response.text()
    return {
      url,
      status: response.status,
      ok: response.ok,
      elapsedMs: Date.now() - startedAt,
      bodyPreview: text.slice(0, 300)
    }
  } catch (error) {
    return {
      url,
      status: -1,
      ok: false,
      elapsedMs: Date.now() - startedAt,
      error: String(error && error.message ? error.message : error)
    }
  }
}

async function main() {
  const results = []
  for (const url of endpoints) {
    results.push(await probe(url))
  }
  const report = {
    generatedAt: new Date().toISOString(),
    results
  }
  const reportDir = path.resolve(__dirname, '../reports')
  fs.mkdirSync(reportDir, { recursive: true })
  const reportFile = path.join(reportDir, 'transport-runtime-report.json')
  fs.writeFileSync(reportFile, JSON.stringify(report, null, 2), 'utf8')
  process.stdout.write(reportFile)
}

main()
