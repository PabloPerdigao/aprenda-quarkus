package org.perdigao.restclient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;
import java.util.concurrent.CompletionStage;

// Representa um cliente que consome uma API externa.
@Path("/pet")
@RegisterRestClient(configKey = "petstore") // identificador próprio para REST Client, para não depender do nome completo do pacote Java no application.properties
public interface PetService {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("findByStatus")
    @Timeout(value = 1000)
    public List<Pet> findByStatus(@QueryParam("status") String status);

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("findByStatus")
    public CompletionStage<List<Pet>> findByStatusAsync(@QueryParam("status") String status);

}
