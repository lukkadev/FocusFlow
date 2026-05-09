package com.focusflow.todoapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

// Liga o auditing pra preencher createdAt/updatedAt sozinho.
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
}
