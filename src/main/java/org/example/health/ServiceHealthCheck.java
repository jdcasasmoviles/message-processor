package org.example.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;
import org.eclipse.microprofile.health.Readiness;

@Liveness
@Readiness
@ApplicationScoped
public class ServiceHealthCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        return HealthCheckResponse.named("Message Publisher Service")
                .up()
                .withData("virtual-threads", "enabled")
                .withData("java-version", System.getProperty("java.version"))
                .withData("available-processors", String.valueOf(Runtime.getRuntime().availableProcessors()))
                .build();
    }
}