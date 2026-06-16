package com.md.baseplatform.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 请求日志拦截器。
 * <p>
 * 在请求处理前记录请求信息，包括 HTTP 方法、请求 URI、客户端 IP 和查询参数。
 * 支持通过 X-Forwarded-For 头部获取真实客户端 IP（适用于代理场景）。
 * </p>
 */
public class RequestLoggingInterceptor implements HandlerInterceptor {

    /**
     * 日志记录器
     */
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    /**
     * 请求处理前的拦截方法。
     * <p>记录请求的基本信息，便于日志追踪和问题排查。</p>
     *
     * @param request  HTTP 请求对象
     * @param response HTTP 响应对象
     * @param handler  处理器对象
     * @return 始终返回 true，允许请求继续处理
     */
    @Override
    public boolean preHandle(@NonNull HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) {
        log.info("[Request] method={} uri={} ip={} query={}",
                request.getMethod(),
                request.getRequestURI(),
                resolveClientIp(request),
                request.getQueryString());
        return true;
    }

    /**
     * 解析客户端真实 IP 地址。
     * <p>优先从 X-Forwarded-For 头部获取（代理场景），否则使用 RemoteAddr。</p>
     *
     * @param request HTTP 请求对象
     * @return 客户端 IP 地址
     */
    private String resolveClientIp(HttpServletRequest request) {
        // 优先获取代理转发的真实 IP
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isEmpty()) {
            // X-Forwarded-For 可能包含多个 IP，取第一个
            return forwarded.split(",")[0].trim();
        }
        // 直接获取远程地址
        return request.getRemoteAddr();
    }
}
