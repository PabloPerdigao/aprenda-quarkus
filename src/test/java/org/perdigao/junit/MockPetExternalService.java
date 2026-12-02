package org.perdigao.junit;

import io.quarkus.test.Mock;
import jakarta.enterprise.context.ApplicationScoped;
import org.perdigao.junit.PetExternalService;
import org.perdigao.restclient.Pet;

import java.util.ArrayList;
import java.util.List;

@Mock
@ApplicationScoped
public class MockPetExternalService extends PetExternalService {

    @Override
    public List<Pet> findByStatus(String status) {
        List<Pet> pets = new ArrayList<>();
        pets.add(new Pet(1L, "Animal Mock"));
        return pets;
    }
}
