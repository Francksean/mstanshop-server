package com.mstan.shop.health.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Endpoint public pour la supervision (UptimeRobot, etc.). Renvoie 200 si l'app répond et que la
 * base est joignable, 503 sinon. GET et HEAD sont acceptés (HEAD est géré automatiquement par Spring).
 */
@Slf4j
@Tag(name = "Health", description = "Supervision de disponibilité")
@RestController
@RequestMapping("/api/health")
@RequiredArgsConstructor
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping
    public ResponseEntity<Map<String, String>> health() {
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            return ResponseEntity.ok(Map.of("status", "UP"));
        } catch (Exception e) {
            log.error("Health check : base de données injoignable", e);
            return ResponseEntity.status(503).body(Map.of("status", "DOWN"));
        }
    }
}
