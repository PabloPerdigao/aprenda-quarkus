package org.perdigao.restclient;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.concurrent.CompletionStage;

// Disponibiliza endpoint da sua própria aplicação.
@Path("/pets")
@Tag(name = "Pets - RESTclient")
public class PetResource {

    // receb injeção de serviço externo - API Pets
    @Inject
    @RestClient
    PetService petService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("findByStatusLocal")
    public List<Pet> findByStatus(@QueryParam("status") String status){
        return  petService.findByStatus(status);
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("findByStatusLocalAsync")
    public CompletionStage<List<Pet>> async(@QueryParam("status") String status){
        return petService.findByStatusAsync(status);
    }
}
