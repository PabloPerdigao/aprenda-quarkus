package org.perdigao.junit;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.perdigao.restclient.Pet;


import java.util.List;

@Path("/animais")
@Tag(name = "Animais - junit")
public class AnimalResource {

    @Inject
    PetExternalService petExternalService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(description = "Busca os animais", summary = "Busca toods os animais cadastrados.")
    @APIResponse(responseCode = "200")
    public List<Animal> buscarTodosAnimais() {
        return Animal.listAll();
    }

    //BUSCA ANIMAL POR ID
    @GET
    @Path("/{idAnimal}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Busca um animal pelo identificador")
    @APIResponse(responseCode = "200")
    @APIResponse(responseCode = "404")
    public Animal buscarUm(@PathParam("idAnimal") Long idAnimal) {
        Animal animal = Animal.findById(idAnimal);
        if (animal == null) {
            throw new NotFoundException();
        }

        return animal;
    }

    // CRIA ANIMAL
    @POST
    @Produces(MediaType.APPLICATION_JSON) // formato de dado que endpoint recebe na requisição
    @Consumes(MediaType.APPLICATION_JSON) // formato de dado que endpoint devolve na resposta
    @Operation(summary = "Cadastra um novo animal")
    @APIResponse(responseCode = "201")
    @Transactional
    public Animal cadastrarAnimal(CadastrarAnimalDTO dto) {
        Animal animal = new Animal();
        animal.setNome(dto.getNome());
        animal.setPeso(dto.getPeso());
        animal.persist();
        return animal;
    }

    //DELETA ANIMAL PELO ID
    @DELETE
    @Path("/{idAnimal}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Apaga um animal pelo identificador")
    @APIResponse(responseCode = "204")
    @Transactional
    public void apagar(@PathParam("idAnimal") Long idAnimal) {
        Animal.delete("id", idAnimal);
    }

    // ATUALIZA ANIAML PELO ID
    @PUT
    @Path("/{idAnimal}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Atualiza o animal")
    @APIResponse(responseCode = "200")
    @Transactional
    public Animal atualizarAnimal(@PathParam("idAnimal") Long idAnimal, AtualizarAnimalDTO dto) {
        Animal animal = Animal.findById(idAnimal);
        animal.setNome(dto.getNome());
        animal.persist(); // atualizar
        return animal;
    }

    // BUSCA ANIMAL EM SERVIÇO REST PET
    @GET
    @Path(("dados-externos"))
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Operation(summary = "Busca animais disponíveis em serviço externo")
    @APIResponse(responseCode = "200")
    public List<Pet> buscaranimalExterno() {
        return petExternalService.findByStatus("available");
    }



}
