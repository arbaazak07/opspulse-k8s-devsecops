package com.opspulse;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OpsController {

    private final Counter requestsTotal;
    private final Counter errorsTotal;

    public OpsController(MeterRegistry registry) {
        this.requestsTotal = Counter.builder("opspulse_requests_total")
                .description("Total simulated traffic requests")
                .register(registry);
        this.errorsTotal = Counter.builder("opspulse_errors_total")
                .description("Total simulated error requests")
                .register(registry);
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> status() throws UnknownHostException {
        String hostname = InetAddress.getLocalHost().getHostName();
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "hostname", hostname,
                "timestamp", Instant.now().toString()
        ));
    }

    @PostMapping("/simulate/traffic")
    public ResponseEntity<Map<String, String>> simulateTraffic() {
        requestsTotal.increment();
        return ResponseEntity.ok(Map.of(
                "result", "traffic simulated",
                "counter", "opspulse_requests_total incremented"
        ));
    }

    @PostMapping("/simulate/error")
    public ResponseEntity<Map<String, String>> simulateError() {
        errorsTotal.increment();
        return ResponseEntity.status(500).body(Map.of(
                "result", "error simulated",
                "counter", "opspulse_errors_total incremented"
        ));
    }
}
