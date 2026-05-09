package com.focusflow.todoapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

// Config do Swagger.
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI focusflowOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("FocusFlow Todo API")
                        .version("1.0.0")
                        .description("""
                                API REST de gerenciamento de tarefas com sistema visual de cores
                                pensado para usuários com TDAH.

                                **Recursos**
                                - CRUD completo de tarefas
                                - Filtros por status, prioridade, cor e categoria
                                - Busca por palavra-chave
                                - Agrupamento visual por cor (pronto para kanban)
                                - Estatísticas agregadas
                                - Paginação e ordenação flexíveis

                                Cada cor do sistema carrega metadados (hex, propósito) para
                                que o frontend renderize de forma consistente sem duplicar
                                mapeamentos.
                                """)
                        .contact(new Contact()
                                .name("FocusFlow")
                                .url("https://github.com/focusflow"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Local")
                ));
    }
}
