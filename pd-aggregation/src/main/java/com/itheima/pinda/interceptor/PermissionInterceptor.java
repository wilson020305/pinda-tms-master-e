package com.itheima.pinda.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.pinda.annotation.RequirePermission;
import com.itheima.pinda.service.IPermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class PermissionInterceptor implements HandlerInterceptor {

    @Autowired
    private IPermissionService permissionService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        RequirePermission requirePermission = handlerMethod.getMethodAnnotation(RequirePermission.class);
        if (requirePermission == null) {
            requirePermission = handlerMethod.getBeanType().getAnnotation(RequirePermission.class);
        }
        if (requirePermission == null) {
            return true;
        }
        List<String> required = Arrays.asList(requirePermission.value());
        if (required.isEmpty()) {
            return true;
        }
        String userId = pickValue(request, new String[]{"userid", "X-User-Id", "userId"}, "userId", "memberId");
        String userRole = pickValue(request, new String[]{"userRole", "X-User-Role"}, "userRole", "role");
        if (!StringUtils.hasText(userId) && !StringUtils.hasText(userRole)) {
            return writeForbidden(response, requirePermission.message());
        }
        String safeUserId = StringUtils.hasText(userId) ? userId : "0";
        boolean allowed = false;
        for (String permissionCode : required) {
            if (permissionService.hasPermission(safeUserId, permissionCode, userRole)) {
                allowed = true;
                break;
            }
        }
        if (!allowed) {
            return writeForbidden(response, requirePermission.message());
        }
        return true;
    }

    private String pickValue(HttpServletRequest request, String[] headers, String... params) {
        if (headers != null) {
            for (String header : headers) {
                String value = request.getHeader(header);
                if (StringUtils.hasText(value)) {
                    return value;
                }
            }
        }
        for (String param : params) {
            String value = request.getParameter(param);
            if (StringUtils.hasText(value)) {
                return value;
            }
        }
        return null;
    }

    private boolean writeForbidden(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json;charset=UTF-8");
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("code", 403);
        payload.put("message", message);
        payload.put("data", null);
        response.getWriter().write(objectMapper.writeValueAsString(payload));
        return false;
    }
}
