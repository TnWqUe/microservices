package com.example.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    /**
     * Возвращает текущего аудитора приложения
     *
     * @return текущий аудитор
     */
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("OLYMPIC_ROUNDS_MS");
    }
}
