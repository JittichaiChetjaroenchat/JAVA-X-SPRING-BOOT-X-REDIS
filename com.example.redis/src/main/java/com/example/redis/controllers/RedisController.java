package com.example.redis.controllers;

import com.example.redis.services.RedisService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class RedisController {
    private final RedisService redisService;

    public RedisController(RedisService redisService) {
        this.redisService = redisService;
    }

    @PostMapping("/set")
    public String setValue(@RequestParam String key,
                           @RequestParam String value,
                           @RequestParam(defaultValue = "60") long ttl) {
        redisService.save(key, value, ttl);
        return "Saved key=" + key + " with value=" + value;
    }

    @GetMapping("/get")
    public Object getValue(@RequestParam String key) {
        return redisService.get(key);
    }

    @DeleteMapping("/delete")
    public String delete(@RequestParam String key) {
        redisService.delete(key);
        return "Deleted key=" + key;
    }
}