package org.perdigao.flyway;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.MigrationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped // apenas uma única instância criada na aplicação
public class MigrationService {

    private static final Logger LOGGER = LoggerFactory.getLogger("MigrationService"); // agrupar logs de várias classes em um mesmo contexto


    @Inject
    Flyway flyway;

    void onStart(@Observes StartupEvent ev) {
        LOGGER.info(("Incializando BD com Flyway"));
        flyway.clean();
        flyway.migrate();
        MigrationInfo current = flyway.info().current(); // recupera última migrationa aplicada
        if(current != null) {
            LOGGER.info(current.getVersion().getVersion());
            LOGGER.info(current.getState().toString());
        } else {
            LOGGER.info("SEM VERSÃO DO FLYWAY");
        }
    }
}
