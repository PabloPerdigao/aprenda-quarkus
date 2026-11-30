package org.perdigao.keycloak;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeType;
import org.eclipse.microprofile.openapi.annotations.security.OAuthFlow;
import org.eclipse.microprofile.openapi.annotations.security.OAuthFlows;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.security.SecurityScheme;


@Path("/computadores")
@SecurityScheme(securitySchemeName = "quarkus-oauth", type = SecuritySchemeType.OAUTH2, flows = @OAuthFlows(password = @OAuthFlow(tokenUrl = "http://localhost:8180/auth/realms/quarkus/protocol/openid-connect/token")))
@Produces(MediaType.TEXT_PLAIN)
public class ComputadoresResource {

    @Inject
    SecurityIdentity identity;

    @GET
    @Path("publico")
    public String publico() {
        return "hello publico";
    }

    @GET
    @Path("protegido")
    @RolesAllowed("user")
    @SecurityRequirement(name = "quarkus-oauth")
    public String protegido() {
        return "hello protegido " + identity.getPrincipal().getName();
    }

}