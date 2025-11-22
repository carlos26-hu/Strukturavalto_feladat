package hu.progmasters.vizsgaremek.service;

import hu.progmasters.vizsgaremek.domain.Machine;
import hu.progmasters.vizsgaremek.domain.Product;
import hu.progmasters.vizsgaremek.domain.Recipe;
import hu.progmasters.vizsgaremek.domain.User;
import hu.progmasters.vizsgaremek.dto.ProductCreateCommand;
import hu.progmasters.vizsgaremek.dto.RecipeCreateCommand;
import hu.progmasters.vizsgaremek.dto.RecipeModifyCommand;
import hu.progmasters.vizsgaremek.dto.infos.ProductInfo;
import hu.progmasters.vizsgaremek.dto.infos.RecipeInfo;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.FoundRecipeException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.PanelIdFoundException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.ProductNotFoundException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.RecipeNotFoundException;
import hu.progmasters.vizsgaremek.repository.ProductRepository;
import hu.progmasters.vizsgaremek.repository.RecipeRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final RecipeRepository recipeRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    public ProductService(ProductRepository productRepository, RecipeRepository recipeRepository,
                          UserService userService, ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.recipeRepository = recipeRepository;
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @Autowired
    MachineService machineService;

    public RecipeInfo createRecipe(RecipeCreateCommand command) {

        Optional<Recipe> recipe = recipeRepository.checkRecipe(command.getProductCode());

        if (recipe.isPresent()) {
            throw new FoundRecipeException(recipe.get());
        }

        Recipe recipeToSave = modelMapper.map(command, Recipe.class);
        recipeToSave.setDeleted(false);
        recipeToSave.setMachineType(command.getMachineType());
        Recipe savedRecipe = recipeRepository.createRecipe(recipeToSave);

        return modelMapper.map(savedRecipe, RecipeInfo.class);
    }

    public List<RecipeInfo> findRecipes(String productCode, String panelCode, String coverCode, String cableCode,
                                        Boolean deleted) {

        List<Recipe> recipes = recipeRepository.findRecipes(productCode, panelCode, coverCode, cableCode, deleted);

        return recipes.stream()
                .map(this::mapToRecipeInfo)
                .collect(Collectors.toList());
    }

    public RecipeInfo findRecipeInfoById(int id) {
        return modelMapper.map(findRecipeById(id), RecipeInfo.class);
    }

    public void deleteRecipe(int id) {

        Optional<Recipe> recipeById = recipeRepository.findRecipeById(id);

        if (recipeById.isEmpty()) {
            throw new RecipeNotFoundException(id);
        }
        recipeRepository.deleteRecipe(recipeById.get());
    }

    public RecipeInfo modifyRecipe(int id, RecipeModifyCommand command) {

        Optional<Recipe> recipeById = recipeRepository.findRecipeById(id);

        if (recipeById.isEmpty()) {
            throw new RecipeNotFoundException(id);
        }

        Recipe recipe = recipeById.get();
        recipe.setPanelCode(command.getPanelCode());
        recipe.setCoverCode(command.getCoverCode());
        recipe.setCableCode(command.getCableCode());
        recipe.setCableLength(command.getCableLength());
        recipe.setCableLengthTolerance(command.getCableLengthTolerance());

        return modelMapper.map(recipe, RecipeInfo.class);
    }

    public ProductInfo createProduct(ProductCreateCommand command) {

        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        Machine machine = machineService.findMachineById(command.getMachineId());
        User user = userService.findUserById(command.getUserId());
        Recipe recipe = findRecipeById(command.getRecipeId());

        Optional<Product> product = productRepository.findProductsByPanelID(command.getPanelId());

        if (product.isPresent()) {
            throw new PanelIdFoundException(product.get().getId());
        }

        Product productToSave = modelMapper.map(command, Product.class);
        productToSave.setMachine(machine);
        productToSave.setUser(user);
        productToSave.setRecipe(recipe);

        Product savedProduct = productRepository.createProduct(productToSave);

        ProductInfo productInfo = modelMapper.map(savedProduct, ProductInfo.class);
        productInfo.setUserId(user.getId());
        productInfo.setMachineNumber(machine.getMachineNumber());
        return productInfo;
    }

    public List<ProductInfo> findProducts(String machinename, String productCode, String panelId, String panelLot,
                                          String coverLot, String cableLot, Boolean deleted) {

        List<Product> products = productRepository.findProducts(machinename, productCode, panelId, panelLot, coverLot,
                cableLot, deleted);

        List<ProductInfo> productInfos = new ArrayList<>();

        for (Product product : products) {
            ProductInfo productInfo = modelMapper.map(product, ProductInfo.class);
            productInfo.setMachineNumber(product.getMachine().getMachineNumber());
            productInfo.setUserId(product.getUser().getId());
            productInfos.add(productInfo);
        }
        return productInfos;
    }

    public Product findProductsById(int id) {

        Optional<Product> productById = productRepository.findProductsById(id);

        if (productById.isEmpty()) {
            throw new ProductNotFoundException(id);
        }
        return productById.get();
    }

    private Recipe findRecipeById(int id) {

        Optional<Recipe> recipeById = recipeRepository.findRecipeById(id);

        if (recipeById.isEmpty()) {
            throw new RecipeNotFoundException(id);
        }
        return recipeById.get();
    }

    private RecipeInfo mapToRecipeInfo(Recipe recipe) {
        return modelMapper.map(recipe, RecipeInfo.class);
    }

}