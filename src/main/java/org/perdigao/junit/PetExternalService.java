package org.perdigao.junit;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.perdigao.restclient.Pet;
import org.perdigao.restclient.PetService;

import java.util.List;

@ApplicationScoped
public class PetExternalService {

    @Inject
    @RestClient
    PetService petService;

    public List<Pet> findByStatus(String status) {
        return petService.findByStatus(status);
    }
}
