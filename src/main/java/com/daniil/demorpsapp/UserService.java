package com.daniil.demorpsapp;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final InMemoryUserRepository repo;
    private final AuditService auditService;
    private final Timer requestTimer;

    public UserService(InMemoryUserRepository repo, AuditService auditService, MeterRegistry registry) {
        this.repo = repo;
        this.auditService = auditService;
        this.requestTimer = registry.timer("users.request.latency");
    }

    public List<User> listUsers() {
        return requestTimer.record(() -> repo.findAll());
    }

    public Optional<User> getUser(int id) {
        return requestTimer.record(() -> repo.findById(id));
    }

    public User createUser(User user) {
        User saved = repo.save(user);
        auditService.logAsync("create", saved);
        return saved;
    }

    public Optional<User> updateUser(int id, User user) {
        return repo.findById(id).map(existing -> {
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            repo.save(existing);
            auditService.logAsync("update", existing);
            return existing;
        });
    }

    public boolean deleteUser(int id) {
        Optional<User> u = repo.findById(id);
        if (u.isPresent()) {
            repo.deleteById(id);
            auditService.logAsync("delete", u.get());
            return true;
        }
        return false;
    }
}
