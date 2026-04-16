package es.gob.justicia.pms.bmchelix.mock.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(MockProperties.class)
public class MockConfig {
}
