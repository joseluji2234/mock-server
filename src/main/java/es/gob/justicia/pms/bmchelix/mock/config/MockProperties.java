package es.gob.justicia.pms.bmchelix.mock.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "bmchelix.mock")
public record MockProperties(long simulateLatencyMs) {
}
