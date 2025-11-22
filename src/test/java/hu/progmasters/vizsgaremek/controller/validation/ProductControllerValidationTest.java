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
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class ProductControllerValidationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void test_Create_Recipe_ProductCode_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("productCode")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Recipe_DoubleProductCode_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Recipe")))
                .andExpect(jsonPath("$[0].errorMessage", is("Recipe with productcode P0001 is found.")));
    }

    @Test
    void test_Create_Recipe_PanelCode_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("panelCode")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Recipe_coverCode_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("coverCode")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Recipe_CableCode_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("cableCode")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Recipe_CableLength_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("cableLength")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Recipe_CableTolerance_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("cableLengthTolerance")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Recipe_MachineTypeFalseValue_NotValid() throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0001\",\n" +
                " \"panelCode\": \"PP0001\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"500\",\n" +
                " \"cableLengthTolerance\": \"10\",\n" +
                " \"machineType\": \"90\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("machineType")))
                .andExpect(jsonPath("$[0].errorMessage", is("Invalid types")));
    }


    @Test
    void test_Create_Product_MachineNotExist_NotValid() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);
        CreateTestObjects.create_Test_Recipe(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"PL0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Machine")))
                .andExpect(jsonPath("$[0].errorMessage", is("Machine with id 1 is not found.")));
    }

    @Test
    void test_Create_Product_RecipeNotExist_NotValid() throws Exception {

        CreateTestObjects.create_Test_User(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"PL0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Recipe")))
                .andExpect(jsonPath("$[0].errorMessage", is("Recipe with id 1 is not found.")));
    }

    @Test
    void test_Create_Product_UserNotExist_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"PL0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("User")))
                .andExpect(jsonPath("$[0].errorMessage", is("User with registration id 1 is not found.")));
    }

    @Test
    void test_Create_Product_ProductLot_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("productLot")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Product_DoubleProductLot_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputCommand));

        String command = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(command))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("Product")))
                .andExpect(jsonPath("$[0].errorMessage", is("Panel build in Product, product id  1")));
    }

    @Test
    void test_Create_Product_PanelLot_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("panelId")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Product_CoverLot_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("coverLot")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Product_CableLot_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"\",\n" +
                " \"productionTime\": \"2022-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("cableLot")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be blank")));
    }

    @Test
    void test_Create_Product_Time_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("productionTime")))
                .andExpect(jsonPath("$[0].errorMessage", is("must not be null")));
    }

    @Test
    void test_Create_Product_ProductionTime_Future_NotValid() throws Exception {

        CreateTestObjects.create_Test_Recipe(mockMvc);
        CreateTestObjects.create_Test_Machine(mockMvc);
        CreateTestObjects.create_Test_User(mockMvc);

        String inputCommand = "{\n" +
                " \"machineId\": 1,\n" +
                " \"recipeId\": 1,\n" +
                " \"userId\": 1,\n" +
                " \"productLot\": \"P0001\",\n" +
                " \"panelId\": \"PP0001\",\n" +
                " \"panelLot\": \"PPL0001\",\n" +
                " \"coverLot\": \"PCL0001\",\n" +
                " \"cableLot\": \"PKL0001\",\n" +
                " \"productionTime\": \"2032-01-01T00:00:00.000+00:00\"\n" +
                "}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(inputCommand))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$[0].field", is("productionTime")))
                .andExpect(jsonPath("$[0].errorMessage", is("must be past date")));
    }
}
