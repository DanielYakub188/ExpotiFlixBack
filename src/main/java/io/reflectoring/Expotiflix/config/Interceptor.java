package io.reflectoring.Expotiflix.config;


import io.reflectoring.Expotiflix.model.LogDeAcceso;
import io.reflectoring.Expotiflix.repository.AccessLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.catalina.AccessLog;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.time.LocalDateTime;
import java.util.logging.Logger;



@Component
public class Interceptor implements HandlerInterceptor{

    private final AccessLogRepository accessLogRepository;

    public Interceptor(AccessLogRepository accessLogRepository) {
        this.accessLogRepository = accessLogRepository;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token = request.getHeader("Authorization");
        String path = request.getRequestURI();

        LogDeAcceso log = new LogDeAcceso();
        log.setToken(token != null ? token : "SIN TOKEN");
        log.setPath(path);
        log.setAccessTime(LocalDateTime.now());

        accessLogRepository.save(log); // ✅ Se guarda en BBDD

        return true;
    }
}
