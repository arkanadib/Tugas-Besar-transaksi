package ui.ft.ccit.faculty.transaksi.config;

import org.springdoc.core.configuration.SpringDocDataRestConfiguration;
import org.springdoc.core.configuration.SpringDocHateoasConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Configuration;

/**
 * Exclude SpringDoc configurations yang tidak kompatibel dengan Spring Boot 4.0
 * Error: HateoasProperties class not found (moved in SB4)
 */
@Configuration
@EnableAutoConfiguration(exclude = {
        SpringDocDataRestConfiguration.class,
        SpringDocHateoasConfiguration.class
})
public class SpringDocExclusionConfig {
}
