package com.heartbeat.monitoring.heartbeat_hq.controller;

import com.heartbeat.monitoring.heartbeat_hq.model.MonitoredApi;
import com.heartbeat.monitoring.heartbeat_hq.repositories.MonitoredApiRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MonitoredApiController {

    private final MonitoredApiRepository repository;

    @GetMapping
    public List<MonitoredApi> getAllApis() {
        return repository.findAll();
    }

    @PostMapping
    public MonitoredApi createApi(@RequestBody MonitoredApi api) {
        return repository.save(api);
    }

    @DeleteMapping("/{id}")
    public void deleteApi(@PathVariable Long id) {
        repository.deleteById(id);
    }
}