package org.perdigao.fault;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.Random;

@Path("/fault")
public class FaultResource {


    @GET
    @Path("timeout")
    // timeout
    @Produces(MediaType.TEXT_PLAIN)
    public String timeout() throws InterruptedException {

        Thread.sleep(new Random().nextInt(500));
        return "hello timeout";
    }
}
