package org.perdigao.openapi;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/Usuarios")
@Tag(name ="Usuarios")
public class UsuarioResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(description = "Busca  e retorna lista referente a todos usuários cdastrados no sitema", summary = "Busca todos usuários cadastrados.")
    public List<Usuario> buscarUsuarios() {
        return Usuario.listAll();
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public String adicionarUsuario(@RequestBody Usuario usuario) {
        return "Usuario criado";
    }

    @GET
    @Path("{idUsuario}/produtos")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(description = "Busca produtos de um usuário")
    @Tag(name = "usuarios")
    @Tag(name = "produtos")
    @APIResponse(
        responseCode = "200",
        description = "OK"
    ) @APIResponse(
        responseCode = "400",
        description = "Caso usuário não exista"
    )
    public List<Usuario> buscaUsuarios(@QueryParam("idUsuario") Integer idUsuario) {
        return Usuario.listAll();
    }
}
