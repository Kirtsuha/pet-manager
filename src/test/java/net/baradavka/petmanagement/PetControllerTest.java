package net.baradavka.petmanagement;

import net.baradavka.petmanagement.domain.Pet;
import net.baradavka.petmanagement.domain.User;
import net.baradavka.petmanagement.dto.PetDto;
import net.baradavka.petmanagement.dto.UserDto;
import net.baradavka.petmanagement.service.PetUserOrchestrator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
public class PetControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PetUserOrchestrator orchestrator;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessfullyCreatePet() throws Exception {
        var user = new User(
                "pasha", "pasha@mail.com", 33, null
        );
        UserDto userSaved = orchestrator.createUser(new UserDto(user, null));
        var pet = new Pet(
                userSaved.getId(), "pasha-dog"
        );
        String petJson = objectMapper.writeValueAsString(pet);
        String createdPetJson = mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petJson)
                )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();
        Pet petResponse = objectMapper.readValue(createdPetJson, Pet.class);

        Assertions.assertNotNull(petResponse.getId());
        Assertions.assertEquals(petResponse.getName(), pet.getName());
    }

    @Test
    void shouldNotCreatePetWhenRequestNotValid() throws Exception {
        var user = new User(
                "pasha", "pasha@mail.com", 33, null
        );
        UserDto userSaved = orchestrator.createUser(new UserDto(user, null));
        var pet = new Pet(
                userSaved.getId(), null
        );

        String petJson = objectMapper.writeValueAsString(pet);
        String createdPetJson = mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petJson)
                )
                .andExpect(status().is(400))
                .andReturn()
                .getResponse()
                .getContentAsString();
    }

    @Test
    void shouldNotCreatePetWhenUserNotExist() throws Exception {
        var pet = new Pet(
                0L, null
        );

        String petJson = objectMapper.writeValueAsString(pet);
        String createdPetJson = mockMvc.perform(post("/api/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petJson)
                )
                .andExpect(status().is(400))
                .andReturn()
                .getResponse()
                .getContentAsString();
    }

    @Test
    void shouldSuccessfullySearchPetById() throws Exception {
        var user = new User(
                "pasha", "pasha@mail.com", 33, null
        );
        UserDto userSaved = orchestrator.createUser(new UserDto(user, null));
        var pet = new Pet(
                userSaved.getId(), "dog"
        );
        PetDto petSaved = orchestrator.createPetWithUser(new PetDto(pet));
        String petJson = mockMvc.perform(get("/api/pets/{id}", petSaved.getId())
                )
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var foundPet = objectMapper.readValue(petJson, PetDto.class);
        org.assertj.core.api.Assertions.assertThat(petSaved)
                .usingRecursiveAssertion()
                .isEqualTo(foundPet);
    }

    @Test
    void shouldReturnNotFoundWhenPetNotPresent() throws Exception {
        String userJson = mockMvc.perform(get("/api/pets/{id}", Integer.MAX_VALUE)
                )
                .andExpect(status().isNotFound())
                .andReturn()
                .getResponse()
                .getContentAsString();

    }
}
