package org.perdigao.monitoramento.openapi;

import jakarta.ws.rs.core.Application;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Info;

// Formatação Documentação Serviços
@OpenAPIDefinition(
        info = @Info(
                description = "Conjunto de endpoints para praticar Quakrus",
                title = "aprenda-quarkus",
                version = "0.0.1"
        )
)
public class MinhaAplicacao extends Application {
}
