package com.daniil.demorpsapp;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryUserRepository {
    private final ConcurrentHashMap<Integer, User> storage = new ConcurrentHashMap<>();
    private final AtomicInteger idGen = new AtomicInteger(1);

    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<User> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    public User save(User user) {
        if (user.getId() == null || user.getId() == 0) {
            user.setId(idGen.getAndIncrement());
        }
        storage.put(user.getId(), user);
        return user;
    }

    public void deleteById(int id) {
        storage.remove(id);
    }
}
