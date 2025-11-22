package hu.progmasters.vizsgaremek.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class MachineControllerTestIT {

    @Autowired
    MockMvc mockMvc;

    @Test
    void test_getMachine_EmptyList() throws Exception {

        mockMvc.perform(get("/api/machines"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_getMachineStatus_EmptyList() throws Exception {

        mockMvc.perform(get("/api/status"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_OneMachine_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_Machine(mockMvc);

        mockMvc.perform(get("/api/machines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].machineNumber", is("ASSY01")))
                .andExpect(jsonPath("$[0].machineType", is("assy90")));
    }

    @Test
    void test_OneMachineStatus_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_Machine(mockMvc);

        mockMvc.perform(get("/api/machines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].machineNumber", is("ASSY01")))
                .andExpect(jsonPath("$[0].machineType", is("assy90")));

        mockMvc.perform(get("/api/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].machineId", is(1)))
                .andExpect(jsonPath("$[0].statusType", is("STOP")))
                .andExpect(jsonPath("$[0].description", is("Machine created")))
                .andExpect(jsonPath("$[0].active", is(true)));
    }

    @Test
    void test_MultipleMachine_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_Other_Machine(mockMvc);

        mockMvc.perform(get("/api/machines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].machineNumber", is("ASSY01")))
                .andExpect(jsonPath("$[0].machineType", is("assy90")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].machineNumber", is("ASSY02")))
                .andExpect(jsonPath("$[1].machineType", is("assy90")));
    }

    @Test
    void test_getMachine_NotExist() throws Exception {

        mockMvc.perform(get("/api/machines/1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Machine")))
                .andExpect(jsonPath("$[0].errorMessage", is("Machine with id 1 is not found.")));
    }

    @Test
    void test_ModifyMachineStatus() throws Exception {

        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_Product(mockMvc);

        String command = "{\n" +
                " \"statusType\": \"RUN\",\n" +
                " \"productId\": 1,\n" +
                " \"startTime\": \"2022-01-02T00:00:00.000+00:00\",\n" +
                " \"description\": \"PRODUCTION START\"\n" +
                "}";

        mockMvc.perform(put("/api/status/1")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(command))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(2)))
                .andExpect(jsonPath("$.machineId", is(1)))
                .andExpect(jsonPath("$.statusType", is("RUN")))
                .andExpect(jsonPath("$.startTime", is("2022-01-02T00:00:00.000+00:00")))
                .andExpect(jsonPath("$.description", is("PRODUCTION START")))
                .andExpect(jsonPath("$.active", is(true)));
    }
}






