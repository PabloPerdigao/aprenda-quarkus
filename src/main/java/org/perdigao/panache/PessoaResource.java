package org.perdigao.panache;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/pessoas")
@Tag( name = "Pessoas - Panache")
public class PessoaResource {

    // usando repositorio
    @Inject
    PessoaRepositorio repositorio;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Pessoa> buscarPessoas() {
        return repositorio.listAll();
    }


    @POST
    @Consumes
    @Transactional // permitir fazer operação que altera o banco
    public String addPessoa(@RequestBody IncluirPessoaDTO dto) {
        // objeto
        Pessoa pessoa = new Pessoa();
        // atribuindo novos valores
        pessoa.setNome(dto.getNome());
        pessoa.setTipo(dto.getTipo());
        // atualiza dados
        pessoa.persist();

        // consulta por nome retorna resultado em lista
        Pessoa.list("nome", "pablo");

        return "hello";

    }
}


