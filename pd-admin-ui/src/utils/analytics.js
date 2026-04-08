import envConfig from '@/config/env'

function nowIso() {
  return new Date().toISOString()
}

function randomId() {
  return 'evt_' + Date.now() + '_' + Math.random().toString(16).slice(2, 10)
}

function getDeviceType() {
  if (typeof navigator === 'undefined') return 'unknown'
  const ua = String(navigator.userAgent || '').toLowerCase()
  if (ua.includes('miniprogram') || ua.includes('micromessenger')) return 'miniapp'
  if (ua.includes('mobile') || ua.includes('android') || ua.includes('iphone') || ua.includes('ipad')) return 'mobile'
  return 'pc'
}

function safeJsonParse(str) {
  try {
    return JSON.parse(str)
  } catch (_) {
    return null
  }
}

function getSessionId() {
  try {
    const key = 'tms_session_id'
    const existing = sessionStorage.getItem(key)
    if (existing) return existing
    const id = 's_' + Date.now() + '_' + Math.random().toString(16).slice(2, 10)
    sessionStorage.setItem(key, id)
    return id
  } catch (_) {
    return ''
  }
}

function getUserContext() {
  try {
    const token = localStorage.getItem('TOKEN')
    const tokenObj = safeJsonParse(token)
    const userId = localStorage.getItem('userId') || localStorage.getItem('memberId') || tokenObj?.userId || ''
    const orgId = localStorage.getItem('orgId') || tokenObj?.orgId || ''
    const tenantId = localStorage.getItem('tenantId') || tokenObj?.tenantId || ''
    const userRole = localStorage.getItem('userRole') || tokenObj?.userRole || ''
    return { userId, orgId, tenantId, userRole }
  } catch (_) {
    return { userId: '', orgId: '', tenantId: '', userRole: '' }
  }
}

function getPagePath() {
  try {
    const hash = window.location.hash || ''
    if (hash.startsWith('#')) return hash.slice(1) || '/'
    return window.location.pathname || '/'
  } catch (_) {
    return '/'
  }
}

function enqueue(event) {
  try {
    const key = 'tms_analytics_queue'
    const raw = localStorage.getItem(key)
    const list = Array.isArray(safeJsonParse(raw)) ? safeJsonParse(raw) : []
    list.push(event)
    localStorage.setItem(key, JSON.stringify(list.slice(-500)))
  } catch (_) {
    return
  }
}

function flushViaBeacon(url, events) {
  try {
    if (typeof navigator !== 'undefined' && typeof navigator.sendBeacon === 'function') {
      const blob = new Blob([JSON.stringify(events)], { type: 'application/json' })
      return navigator.sendBeacon(url, blob)
    }
  } catch (_) {
    return false
  }
  return false
}

function flushViaFetch(url, events) {
  try {
    return fetch(url, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(events),
      keepalive: true,
      credentials: 'include'
    }).then(() => true).catch(() => false)
  } catch (_) {
    return Promise.resolve(false)
  }
}

function getEndpoint() {
  return envConfig?.VUE_APP_ANALYTICS_ENDPOINT || ''
}

function shouldSend(eventName) {
  if (!eventName) return false
  return eventName.startsWith('tms_')
}

function buildBasePayload() {
  const { userId, orgId, tenantId, userRole } = getUserContext()
  return {
    app_version: envConfig?.VUE_APP_TITLE ? `admin-ui@${envConfig.VUE_APP_TITLE}` : 'admin-ui',
    session_id: getSessionId(),
    user_id: userId,
    user_role: userRole,
    org_id: orgId,
    tenant_id: tenantId,
    page_path: getPagePath(),
    route_name: '',
    device_type: getDeviceType()
  }
}

export function track(eventName, props = {}, options = {}) {
  if (!shouldSend(eventName)) return

  const base = buildBasePayload()
  const payload = {
    event_id: randomId(),
    event_time: nowIso(),
    event_name: eventName,
    ...base,
    route_name: options.routeName || base.route_name,
    referrer_path: options.referrerPath || '',
    success: options.success !== undefined ? Boolean(options.success) : true,
    latency_ms: options.latencyMs,
    error_code: options.errorCode,
    error_msg: options.errorMsg,
    props: props && typeof props === 'object' ? props : {}
  }

  const endpoint = getEndpoint()
  if (!endpoint) {
    enqueue(payload)
    return
  }

  const events = [payload]
  const beaconOk = flushViaBeacon(endpoint, events)
  if (beaconOk) return
  flushViaFetch(endpoint, events).then((ok) => {
    if (!ok) enqueue(payload)
  })
}

export function trackPageView(to, from) {
  track('tms_page_view', {
    to_path: to?.path || '',
    to_name: to?.name || '',
    from_path: from?.path || '',
    from_name: from?.name || ''
  }, {
    routeName: to?.name || '',
    referrerPath: from?.path || '',
    success: true
  })
}

export function trackApiResult(payload) {
  const allow = [
    '/anno/dashboard/data',
    '/order',
    '/transport-api',
    '/transport-order-manager',
    '/reconciliation',
    '/payable',
    '/cargo',
    '/partner',
    '/location-api',
    '/geofence-api',
    '/gate/user/customer'
  ]
  const url = String(payload?.url || '')
  if (!allow.some((p) => url.includes(p))) return

  track('tms_api_result', {
    api: url,
    method: payload?.method || '',
    http_status: payload?.httpStatus,
    biz_code: payload?.bizCode
  }, {
    routeName: payload?.routeName || '',
    referrerPath: payload?.referrerPath || '',
    success: payload?.success !== false,
    latencyMs: payload?.latencyMs,
    errorCode: payload?.errorCode,
    errorMsg: payload?.errorMsg
  })
}

export default {
  track,
  trackPageView,
  trackApiResult
}
