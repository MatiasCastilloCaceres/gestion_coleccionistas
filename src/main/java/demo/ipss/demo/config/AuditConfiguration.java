package demo.ipss.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import java.util.Optional;

@Configuration
public class AuditConfiguration {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return new AuditorAware<String>() {
            @Override
            public Optional<String> getCurrentAuditor() {
                // En una aplicación real, esto vendría del contexto de seguridad
                // Aquí usamos un usuario por defecto
                String username = System.getProperty("user.name");
                if (username == null || username.isEmpty()) {
                    username = "SYSTEM";
                }
                return Optional.of(username);
            }
        };
    }
}
