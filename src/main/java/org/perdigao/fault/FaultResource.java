package org.perdigao.fault;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;

import java.util.Random;


@Path("/fault")
public class FaultResource {


    @GET
    @Path("timeout")
    @Timeout(value = 100) // falha se tempo >= 100ms
    @Produces(MediaType.TEXT_PLAIN)
    @Fallback(fallbackMethod = "fallback")
    public String timeout() throws InterruptedException {

        Thread.sleep(new Random().nextInt(500));
        return "hello timeout";
    }

    public String fallback() throws InterruptedException {
        return "hello fallback timeout";
    }


    @GET
    @Path("retry")
    @Retry(maxRetries = 1) // qtd max vezes a tentar após falha
    @Produces(MediaType.TEXT_PLAIN)
    public String retry() throws InterruptedException {

        if (new Random().nextBoolean()) {
            throw  new NullPointerException();
        }
        return "hello retry";
    }

    @GET
    @Path("circuit")
    @Produces(MediaType.TEXT_PLAIN)
    @CircuitBreaker(requestVolumeThreshold = 5, failureRatio = 0.5, delay = 10000, successThreshold = 3)
    // qtd transações / taxa de falhas sobre total / após delay circuito meio aberto / qtd tentativas sucesso necesssárias p fechar circuito(ok)
    public String circuitBreaker() throws InterruptedException {

        if (new Random().nextInt(3) >= 2) {
            throw  new NullPointerException();
        }
        return "hello circuitBreaker";
    }






}
