package com.itheima.pinda.authority.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.itheima.pinda.authority.annotation.RequirePermission;
import com.itheima.pinda.authority.biz.service.auth.ResourceService;
import com.itheima.pinda.authority.dto.auth.ResourceQueryDTO;
import com.itheima.pinda.authority.entity.auth.Resource;
import com.itheima.pinda.base.R;
import com.itheima.pinda.context.BaseContextHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;

@Component
public class PermissionInterceptor implements HandlerInterceptor {

    @Autowired
    private ResourceService resourceService;
    @Value("${auth.permission.enabled:true}")
    private boolean permissionEnabled;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!permissionEnabled) {
            return true;
        }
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
        Long userId = BaseContextHandler.getUserId();
        if (userId == null || userId == 0L) {
            return writeForbidden(response, requirePermission.message());
        }
        ResourceQueryDTO queryDTO = new ResourceQueryDTO();
        queryDTO.setUserId(userId);
        List<Resource> resources = resourceService.findVisibleResource(queryDTO);
        if (resources == null || resources.isEmpty()) {
            return writeForbidden(response, requirePermission.message());
        }
        boolean allowed = resources.stream()
                .anyMatch(resource -> resource != null && required.contains(resource.getCode()));
        if (!allowed) {
            return writeForbidden(response, requirePermission.message());
        }
        return true;
    }

    private boolean writeForbidden(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(JSONObject.toJSONString(R.fail(message)));
        return false;
    }
}
