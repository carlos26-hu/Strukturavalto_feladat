package hu.progmasters.vizsgaremek.service;

import hu.progmasters.vizsgaremek.domain.Recipe;
import hu.progmasters.vizsgaremek.dto.RecipeCreateCommand;
import hu.progmasters.vizsgaremek.dto.RecipeModifyCommand;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.FoundRecipeException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.RecipeNotFoundException;
import hu.progmasters.vizsgaremek.repository.RecipeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    RecipeRepository recipeRepository;

    @InjectMocks
    ProductService productService;

    @Test
    void test_Recipe_Create_Exist_Recipe() {

        Recipe recipe = new Recipe(1, "P0001", "PP0001", "PC0001", "PK0001",
                "100", "3", false, "assy90", null);

        when(recipeRepository.checkRecipe(any())).thenReturn(Optional.of(recipe));

        assertThrows(FoundRecipeException.class, () -> productService.createRecipe(new RecipeCreateCommand(
                "P0001", "PP0001", "PC0001", "PK0001", "100",
                "3", "assy90")));
    }

    @Test
    void test_User_ModifyRecipe_NotExist_Recipe() {

        when(recipeRepository.findRecipeById(1)).thenReturn(Optional.empty());

        assertThrows(RecipeNotFoundException.class, () -> productService.modifyRecipe(
                1, new RecipeModifyCommand("PP0001", "PC0001", "PK0001", "100",
                        "3")));
    }
}
