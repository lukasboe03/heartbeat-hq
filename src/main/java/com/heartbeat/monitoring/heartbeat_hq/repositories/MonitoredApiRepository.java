package com.heartbeat.monitoring.heartbeat_hq.repositories;

import com.heartbeat.monitoring.heartbeat_hq.model.MonitoredApi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitoredApiRepository extends JpaRepository<MonitoredApi, Long> {
}