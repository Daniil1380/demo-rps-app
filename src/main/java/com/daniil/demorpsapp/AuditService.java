package com.daniil.demorpsapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class AuditService {
    private static final Logger logger = LoggerFactory.getLogger(AuditService.class);

    @Async("taskExecutor")
    public CompletableFuture<Void> logAsync(String op, User user) {
        // эмуляция асинхронной аудиторской записи и уведомлений
        logger.info("AUDIT {} userId={} name={} email={}", op, user.getId(), user.getName(), user.getEmail());
        // Здесь можно добавить отправку уведомления (например HTTP, Kafka и т.д.)
        return CompletableFuture.completedFuture(null);
    }
}
