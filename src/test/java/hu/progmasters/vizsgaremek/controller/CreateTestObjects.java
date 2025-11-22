package hu.progmasters.vizsgaremek.controller;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
public class CreateTestObjects {

    private final MockMvc mockMvc;

    public CreateTestObjects(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    public static void create_Test_User(MockMvc mockMvc) throws Exception {

        String inputCommand = "{\n" +
                " \"taxNumber\": \"123456\",\n" +
                " \"name\": \"Jeno\",\n" +
                " \"placeOfBirth\": \"Budapest\",\n" +
                " \"dateOfBirth\": \"2020-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputCommand));
    }

    public static void create_Test_OtherUser(MockMvc mockMvc) throws Exception {

        String inputCommand = "{\n" +
                " \"taxNumber\": \"654321\",\n" +
                " \"name\": \"Bela\",\n" +
                " \"placeOfBirth\": \"Rácalmás\",\n" +
                " \"dateOfBirth\": \"1950-01-01\"\n" +
                "}";

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputCommand));
    }

    public static void create_Test_Recipe(MockMvc mockMvc) throws Exception {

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
                .content(inputCommand));
    }

    public static void createTestOtherRecipe(MockMvc mockMvc) throws Exception {

        String inputCommand = "{\n" +
                " \"productCode\": \"P0002\",\n" +
                " \"panelCode\": \"PP0002\",\n" +
                " \"coverCode\": \"PC0001\",\n" +
                " \"cableCode\": \"PK0001\",\n" +
                " \"cableLength\": \"700\",\n" +
                " \"cableLengthTolerance\": \"12\",\n" +
                " \"machineType\": \"assy180\"\n" +
                "}";

        mockMvc.perform(post("/api/recipes")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputCommand));
    }

    public static void create_Test_Machine(MockMvc mockMvc) throws Exception {

        String inputMachineCommand = "{\n" +
                " \"machineNumber\": \"ASSY01\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/machines")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputMachineCommand));
    }

    public static void create_Test_Other_Machine(MockMvc mockMvc) throws Exception {

        String inputMachineCommand = "{\n" +
                " \"machineNumber\": \"ASSY02\",\n" +
                " \"machineType\": \"assy90\"\n" +
                "}";

        mockMvc.perform(post("/api/machines")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(inputMachineCommand));
    }

    public static void create_Test_Product(MockMvc mockMvc) throws Exception {

        create_Test_Machine(mockMvc);
        create_Test_User(mockMvc);
        create_Test_Recipe(mockMvc);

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
                .content(inputCommand));
    }
}