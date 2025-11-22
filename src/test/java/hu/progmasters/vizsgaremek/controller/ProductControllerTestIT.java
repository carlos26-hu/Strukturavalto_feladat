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
public class ProductControllerTestIT {

    @Autowired
    MockMvc mockMvc;

    @Test
    void test_getRecipe_emptyList() throws Exception {

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_getProduct_emptyList() throws Exception {

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void test_OneRecipe_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].productCode", is("P0001")))
                .andExpect(jsonPath("$[0].panelCode", is("PP0001")))
                .andExpect(jsonPath("$[0].coverCode", is("PC0001")))
                .andExpect(jsonPath("$[0].cableCode", is("PK0001")))
                .andExpect(jsonPath("$[0].cableLength", is("500")))
                .andExpect(jsonPath("$[0].cableLengthTolerance", is("10")))
                .andExpect(jsonPath("$[0].deleted", is(false)))
                .andExpect(jsonPath("$[0].machineType", is("assy90")));
    }

    @Test
    void test_MultipleRecipe_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.createTestOtherRecipe(mockMvc);

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].productCode", is("P0001")))
                .andExpect(jsonPath("$[0].panelCode", is("PP0001")))
                .andExpect(jsonPath("$[0].coverCode", is("PC0001")))
                .andExpect(jsonPath("$[0].cableCode", is("PK0001")))
                .andExpect(jsonPath("$[0].cableLength", is("500")))
                .andExpect(jsonPath("$[0].cableLengthTolerance", is("10")))
                .andExpect(jsonPath("$[0].deleted", is(false)))
                .andExpect(jsonPath("$[0].machineType", is("assy90")))
                .andExpect(jsonPath("$[1].id", is(2)))
                .andExpect(jsonPath("$[1].productCode", is("P0002")))
                .andExpect(jsonPath("$[1].panelCode", is("PP0002")))
                .andExpect(jsonPath("$[1].coverCode", is("PC0001")))
                .andExpect(jsonPath("$[1].cableCode", is("PK0001")))
                .andExpect(jsonPath("$[1].cableLength", is("700")))
                .andExpect(jsonPath("$[1].cableLengthTolerance", is("12")))
                .andExpect(jsonPath("$[1].deleted", is(false)))
                .andExpect(jsonPath("$[1].machineType", is("assy180")));
    }

    @Test
    void test_OneProduct_SuccessFull() throws Exception {

        CreateTestObjects.create_Test_Product(mockMvc);

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].machineNumber", is("ASSY01")))
                .andExpect(jsonPath("$[0].userId", is(1)))
                .andExpect(jsonPath("$[0].productLot", is("PL0001")))
                .andExpect(jsonPath("$[0].panelId", is("PP0001")))
                .andExpect(jsonPath("$[0].panelLot", is("PPL0001")))
                .andExpect(jsonPath("$[0].coverLot", is("PCL0001")))
                .andExpect(jsonPath("$[0].cableLot", is("PKL0001")))
                .andExpect(jsonPath("$[0].productionTime", is("2022-01-01T00:00:00.000+00:00")))
                .andExpect(jsonPath("$[0].deleted", is(false)));
    }

    @Test
    void test_getRecipeById() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);

        mockMvc.perform(get("/api/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.productCode", is("P0001")))
                .andExpect(jsonPath("$.panelCode", is("PP0001")))
                .andExpect(jsonPath("$.coverCode", is("PC0001")))
                .andExpect(jsonPath("$.cableLength", is("500")))
                .andExpect(jsonPath("$.cableLengthTolerance", is("10")))
                .andExpect(jsonPath("$.deleted", is(false)))
                .andExpect(jsonPath("$.machineType", is("assy90")));
    }

    @Test
    void test_getRecipe_NotExist() throws Exception {

        mockMvc.perform(get("/api/recipes/1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Recipe")))
                .andExpect(jsonPath("$[0].errorMessage", is("Recipe with id 1 is not found.")));
    }

    @Test
    void test_Delete_Recipe() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);

        mockMvc.perform(delete("/api/recipes/1"));

        mockMvc.perform(get("/api/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.deleted", is(true)));
    }

    @Test
    void test_Modify_Recipe() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);

        String command = "{\n" +
                " \"panelCode\": \"PP1000\",\n" +
                " \"coverCode\": \"PC1000\",\n" +
                " \"cableCode\": \"PK1000\",\n" +
                " \"cableLength\": \"800\",\n" +
                " \"cableLengthTolerance\": \"15\"\n" +
                "}";


        mockMvc.perform(put("/api/recipes/1")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(command));


        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].productCode", is("P0001")))
                .andExpect(jsonPath("$[0].panelCode", is("PP1000")))
                .andExpect(jsonPath("$[0].coverCode", is("PC1000")))
                .andExpect(jsonPath("$[0].cableLength", is("800")))
                .andExpect(jsonPath("$[0].cableLengthTolerance", is("15")))
                .andExpect(jsonPath("$[0].deleted", is(false)))
                .andExpect(jsonPath("$[0].machineType", is("assy90")));
    }
}
