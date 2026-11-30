
package org.perdigao.monitoramento;

import io.micrometer.core.annotation.Counted;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/carros")
@ApplicationScoped
public class CarrosResource {

    @Inject
    MeterRegistry meterRegistry;

    private final Runtime runtime = Runtime.getRuntime();

    @GET
    @Produces(value = MediaType.APPLICATION_JSON)
    @Counted("contador.busca.carros")
    public String method() {
        return "ka-chow";
    }

    @GET
    @Path("/memoria")
    @Produces(MediaType.TEXT_PLAIN)
    @PostConstruct
    public void registrarGauge() {

        Gauge.builder(
                        "jvm.memory.free",
                        runtime,
                        Runtime::freeMemory
                )
                .description("Quantidade de memória livre na JVM")
                .baseUnit("bytes")
                .register(meterRegistry);
    }
}
