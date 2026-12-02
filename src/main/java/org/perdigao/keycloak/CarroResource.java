package org.perdigao.keycloak;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/Carro")
@Tag(name = "Carro - keycloak")
public class CarroResource {


    @POST // metodo da operação a ser ealziada
    @Consumes(MediaType.APPLICATION_JSON) // indica tipo de dado que deve ser retornado (json)
    @Produces(MediaType.APPLICATION_JSON) // define tipo de dado da resposta
    @RolesAllowed("user")
    public Response criar(Carro carro) {
        return Response.status(Response.Status.CREATED).entity(carro).build(); // acessa status do construtor da entidade de carro retornando objeto criado e código de sats referente criação

    }
}
