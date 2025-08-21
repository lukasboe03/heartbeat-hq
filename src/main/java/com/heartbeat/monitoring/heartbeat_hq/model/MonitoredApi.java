package com.heartbeat.monitoring.heartbeat_hq.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonitoredApi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String url;

    private boolean active;

    private Integer checkIntervalInSeconds;

    private String lastStatus; // z. B. "UP", "DOWN", "TIMEOUT"
    private Long lastResponseTimeMs;

    private OffsetDateTime lastCheckedAt;
}
