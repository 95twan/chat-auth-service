package com.rodemtree.chatservice.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class CacheService {

    private static final Logger log = LoggerFactory.getLogger(CacheService.class);

    private final StringRedisTemplate stringRedisTemplate;

    public boolean delete(Collection<String> keys) {
        try {
            stringRedisTemplate.delete(keys);
            return true;
        } catch (Exception ex) {
            log.error("Redis multi delete failed. keys: {}, cause: {}", keys, ex.getMessage());
        }
        return false;
    }

    public String buildKey(String prefix, String key) {
        return "%s:%s".formatted(prefix, key);
    }

    public String buildKey(String prefix, String firstKey, String secondKey) {
        return "%s:%s:%s".formatted(prefix, firstKey, secondKey);
    }

}
