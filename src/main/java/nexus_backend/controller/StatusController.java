package nexus_backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/api/status")
    public Map<String, String> status() {

        Map<String, String> response = new HashMap<>();

        response.put("application", "NEXUS");
        response.put("version", "1.0.0");
        response.put("environment", "development");
        response.put("status", "running");

        return response;
    }
}