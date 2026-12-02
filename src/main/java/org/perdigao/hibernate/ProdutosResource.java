package org.perdigao.hibernate;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/Produtos")
@Tag(name = "produto - Hibernate")
@Transactional // métodos participam da transação com o banco de dados.
public class ProdutosResource {
    @Inject
    EntityManager entityManager;

    // Busca e retorna lista de produtos
    @GET
    @Produces(value = MediaType.APPLICATION_JSON)
    public List<Produto> getProdutos() {
        return entityManager.createQuery("SELECT p FROM Produto p", Produto.class).getResultList();
    }

    // registra produto
    @POST
    @Consumes(value = MediaType.APPLICATION_JSON)
    public void addproduto(Produto p) {
        entityManager.persist(p);
    }

}
