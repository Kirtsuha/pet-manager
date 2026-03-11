package net.baradavka.petmanagement;

import net.baradavka.petmanagement.domain.User;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PetUserOrchestrator orchestrator;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessfullyCreateUser() throws Exception {
        var user = new User(
                "pasha", "pasha@mail.com", 33, null
        );
        String userJson = objectMapper.writeValueAsString(user);
        String createdUserJson = mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson)
        )
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();
        User userResponse = objectMapper.readValue(createdUserJson, User.class);

        Assertions.assertNotNull(userResponse.getId());
        Assertions.assertEquals(userResponse.getName(), user.getName());
    }

    @Test
    void shouldNotCreateUserWhenRequestNotValid() throws Exception {
        var user = new User(
                null, "pasha@mail.com", 33, null
        );
        String userJson = objectMapper.writeValueAsString(user);
        String createdUserJson = mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson)
                )
                .andExpect(status().is(400))
                .andReturn()
                .getResponse()
                .getContentAsString();
    }

    @Test
    void shouldSuccessfullySearchUserById() throws Exception {
        var user = new User(
                "pasha", "pasha@mail.com", 33, null
        );
        UserDto userSaved = orchestrator.createUser(new UserDto(user, null));
        String userJson = mockMvc.perform(get("/api/users/{id}", userSaved.getId())
        )
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var foundUser = objectMapper.readValue(userJson, UserDto.class);
        org.assertj.core.api.Assertions.assertThat(userSaved)
                .usingRecursiveAssertion()
                .isEqualTo(foundUser);
    }

    @Test
    void shouldReturnNotFoundWhenUserNotPresent() throws Exception {
        String userJson = mockMvc.perform(get("/api/users/{id}", Integer.MAX_VALUE)
                )
                .andExpect(status().isNotFound())
                .andReturn()
                .getResponse()
                .getContentAsString();

    }

}
