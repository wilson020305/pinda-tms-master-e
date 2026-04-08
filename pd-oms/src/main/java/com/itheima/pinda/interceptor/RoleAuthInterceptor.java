package com.itheima.pinda.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.pinda.annotation.RequireRole;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.enums.UserRoleEnum;
import com.itheima.pinda.utils.RoleContext;
import com.itheima.pinda.utils.RoleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;

@Component
public class RoleAuthInterceptor implements HandlerInterceptor {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        RoleContextHolder.set(buildContext(request));
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        RequireRole requireRole = handlerMethod.getMethodAnnotation(RequireRole.class);
        if (requireRole == null) {
            requireRole = handlerMethod.getBeanType().getAnnotation(RequireRole.class);
        }
        if (requireRole == null) {
            return true;
        }
        String roleCode = RoleContextHolder.get() == null ? null : RoleContextHolder.get().getRoleCode();
        UserRoleEnum role = UserRoleEnum.getByCode(roleCode);
        if (role == null) {
            writeForbidden(response, requireRole.message());
            return false;
        }
        if (requireRole.allowAdmin() && role.isSuperAdmin()) {
            return true;
        }
        String[] allowRoles = requireRole.value();
        if (allowRoles.length == 0) {
            return true;
        }
        boolean match = Arrays.stream(allowRoles).anyMatch(item -> item.equalsIgnoreCase(role.getCode()));
        if (!match) {
            writeForbidden(response, requireRole.message());
            return false;
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        RoleContextHolder.clear();
    }

    private RoleContext buildContext(HttpServletRequest request) {
        String role = pickValue(request, "X-User-Role", "userRole", "role");
        String userId = pickValue(request, "X-User-Id", "userId", "memberId");
        String orgId = pickValue(request, "X-Org-Id", "orgId", "currentAgencyId");
        return new RoleContext(role, userId, orgId);
    }

    private String pickValue(HttpServletRequest request, String headerName, String... paramNames) {
        String value = request.getHeader(headerName);
        if (StringUtils.hasText(value)) {
            return value;
        }
        for (String paramName : paramNames) {
            value = request.getParameter(paramName);
            if (StringUtils.hasText(value)) {
                return value;
            }
        }
        return null;
    }

    private void writeForbidden(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json;charset=UTF-8");
        Result<Void> result = Result.forbidden(message);
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}
