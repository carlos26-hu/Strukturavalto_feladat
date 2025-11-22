package hu.progmasters.vizsgaremek.controller.validation;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class UserControllerValidationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void test_CreateUser_TaxNumber_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"taxCardNumber\": \"\",\n" +
                " \"name\": \"Jeno\",\n" +
                " \"placeOfBirth\": \"Budapest\",\n" +
                " \"dateOfBirth\": \"2020-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("taxNumber")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_CreateUser_DoubleTaxNumber_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"taxNumber\": \"123456\",\n" +
                " \"name\": \"Jeno\",\n" +
                " \"placeOfBirth\": \"Budapest\",\n" +
                " \"dateOfBirth\": \"2000-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("User")))
                .andExpect(jsonPath("$[0].errorMessage", is("User with registration id User" +
                        "(id=1, userName=Jeno, taxNumber=123456, placeOfBirth=Budapest," +
                        " dateOfBirth=2000-01-01, deleted=false) is found.")));
    }

    @Test
    void test_CreateUser_Name_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"taxNumber\": \"123456\",\n" +
                " \"name\": \"\",\n" +
                " \"placeOfBirth\": \"Budapest\",\n" +
                " \"dateOfBirth\": \"2020-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("name")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_CreateUser_PlaceOfBirth_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"taxNumber\": \"123456\",\n" +
                " \"name\": \"Jeno\",\n" +
                " \"placeOfBirth\": \"\",\n" +
                " \"dateOfBirth\": \"2020-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("placeOfBirth")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_CreateUser_Date_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"taxNumber\": \"123456\",\n" +
                " \"name\": \"Jeno\",\n" +
                " \"placeOfBirth\": \"Budapest\",\n" +
                " \"dateOfBirth\": \"2030-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("dateOfBirth")))
                .andExpect(jsonPath("$[0].errorMessage", is("must be past date")));
    }
}
