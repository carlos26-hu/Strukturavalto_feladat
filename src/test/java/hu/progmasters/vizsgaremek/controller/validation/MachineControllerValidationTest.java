package hu.progmasters.vizsgaremek.controller.validation;

import hu.progmasters.vizsgaremek.controller.CreateTestObjects;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class MachineControllerValidationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void test_Create_MachineNumber_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"machineNumber\": \"\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/machines")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("machineNumber")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Double_MachineNumber_NotValid() throws Exception {

        String inputMachineCommand = "{\n" +
                " \"machineNumber\": \"ASSY01\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/machines")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputMachineCommand));

        String inputCommand = "{\n" +
                " \"machineNumber\": \"ASSY01\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/machines")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Machine")))
                .andExpect(jsonPath("$[0].errorMessage", is("Machine with machineNumber ASSY01 is found.")));
    }

    @Test
    void test_Create_MachineType_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"machineNumber\": \"ASSY01\",\n" +
                " \"machineType\": \"assy\"\n" +
                "}";

        mockMvc.perform(post("/api/machines")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("machineType")))
                .andExpect(jsonPath("$[0].errorMessage", is("Invalid types")));
    }

    @Test
    void test_Modify_MachineStatus_StatusType_NotValid() throws Exception {

        CreateTestObjects.create_Test_Product(mockMvc);

        String command = "{\n" +
                " \"statusType\": \"\",\n" +
                " \"productId\": 1,\n" +
                " \"startTime\": \"2022-01-02T00:00:00.000+00:00\",\n" +
                " \"description\": \"PRODUCTION START\"\n" +
                "}";

        mockMvc.perform(put("/api/status/1")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(command))
                .andExpect(status().isBadRequest());
    }

    @Test
    void test_ModifyMachineStatus_ProductIdNotExist_NotValid() throws Exception {

        CreateTestObjects.create_Test_Product(mockMvc);

        String command = "{\n" +
                " \"statusType\": \"RUN\",\n" +
                " \"productId\": 5,\n" +
                " \"startTime\": \"2022-01-02T00:00:00.000+00:00\",\n" +
                " \"description\": \"PRODUCTION START\"\n" +
                "}";

        mockMvc.perform(put("/api/status/1")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(command))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Product")))
                .andExpect(jsonPath("$[0].errorMessage", is("Product with id 5 is not found.")));
    }

    @Test
    void test_Create_Machine_StartTime_NotValid() throws Exception {

        CreateTestObjects.create_Test_Product(mockMvc);

        String command = "{\n" +
                " \"statusType\": \"RUN\",\n" +
                " \"productId\": 1,\n" +
                " \"startTime\": \"\",\n" +
                " \"description\": \"PRODUCTION START\"\n" +
                "}";

        mockMvc.perform(put("/api/status/1")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(command))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("startTime")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be null")));
    }

    @Test
    void test_Create_Machine_Description_NotValid() throws Exception {

        CreateTestObjects.create_Test_Product(mockMvc);

        String command = "{\n" +
                " \"statusType\": \"RUN\",\n" +
                " \"productId\": 1,\n" +
                " \"startTime\": \"2022-01-02T00:00:00.000+00:00\",\n" +
                " \"description\": \"\"\n" +
                "}";

        mockMvc.perform(put("/api/status/1")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(command))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("description")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }
}
