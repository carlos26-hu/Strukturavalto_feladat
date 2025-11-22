package hu.progmasters.vizsgaremek.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class UserControllerTestIT {

    @Autowired
    MockMvc mockMvc;

    @Test
    void test_getUser_emptyList() throws Exception {

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_OneUser_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].taxNumber", is("123456")))
                .andExpect(jsonPath("$[0].name", is("Jeno")))
                .andExpect(jsonPath("$[0].placeOfBirth", is("Budapest")))
                .andExpect(jsonPath("$[0].dateOfBirth", is("2020-01-01")));
    }

    @Test
    void test_MultipleUser_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);
        CreateTestObjects.create_Test_OtherUser(mockMvc);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].taxNumber", is("123456")))
                .andExpect(jsonPath("$[0].name", is("Jeno")))
                .andExpect(jsonPath("$[0].placeOfBirth", is("Budapest")))
                .andExpect(jsonPath("$[0].dateOfBirth", is("2020-01-01")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].taxNumber", is("654321")))
                .andExpect(jsonPath("$[1].name", is("Bela")))
                .andExpect(jsonPath("$[1].placeOfBirth", is("Rácalmás")))
                .andExpect(jsonPath("$[1].dateOfBirth", is("1950-01-01")));
    }

    @Test
    void test_getUserByID_Success() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.taxNumber", is("123456")))
                .andExpect(jsonPath("$.name", is("Jeno")))
                .andExpect(jsonPath("$.placeOfBirth", is("Budapest")))
                .andExpect(jsonPath("$.dateOfBirth", is("2020-01-01")));
    }

    @Test
    void test_getUser_NotExist() throws Exception {

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("User")))
                .andExpect(jsonPath("$[0].errorMessage", is("User with registration id 1 is not found.")));
    }

    @Test
    void test_Delete_User() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);

        mockMvc.perform(delete("/api/users/1"));

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.deleted", is(true)));
    }

    @Test
    void modify_User_Name() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);

        String command = "{\n" +
                " \"name\": \"Bela\"\n" +
                "}";

        mockMvc.perform(put("/api/users/1")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(command));

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("Bela")));
    }
}

