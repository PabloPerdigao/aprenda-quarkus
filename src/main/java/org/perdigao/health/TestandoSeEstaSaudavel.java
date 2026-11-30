package org.perdigao.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;


@Liveness // verifica se aplicação está ativa e em execução e retorna resultado no endpoint /q/health/live
@ApplicationScoped
// define ciclo de vida da Classe de verificação do health Check -  garante instância única da aplicação a ser verificada
public class TestandoSeEstaSaudavel implements HealthCheck {
    @Override // indica que um metodo está sobrescrevendo o que fora herdado
    public HealthCheckResponse call() {
        return HealthCheckResponse.named("testando-se-esta-saudavel").up().build();
    }
}
