package hu.progmasters.vizsgaremek.controller;


import hu.progmasters.vizsgaremek.dto.ProductCreateCommand;
import hu.progmasters.vizsgaremek.dto.RecipeCreateCommand;
import hu.progmasters.vizsgaremek.dto.RecipeModifyCommand;
import hu.progmasters.vizsgaremek.dto.infos.ProductInfo;
import hu.progmasters.vizsgaremek.dto.infos.RecipeInfo;
import hu.progmasters.vizsgaremek.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "operation on recipes and products")
public class ProductController {

    private final ProductService productService;
    private static final Logger LOGGER = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping("/recipes")
    @Operation(summary = "Create new Recipe")
    public ResponseEntity<RecipeInfo> createRecipe(@Valid @RequestBody RecipeCreateCommand command) {

        LOGGER.info("Http request, POST /api/recipes, body: " + command.toString());
        RecipeInfo info = productService.createRecipe(command);

        return new ResponseEntity<>(info, HttpStatus.CREATED);
    }

    @GetMapping("/recipes")
    @Operation(summary = "List recipes by product code, panel code, cover code, cable code. Delete parameter shows the" +
            " deleted entities too ")
    public ResponseEntity<List<RecipeInfo>> findRecipes
            (@RequestParam(value = "productCode", required = false) String productCode,
             @RequestParam(value = "panelCode", required = false) String panelCode,
             @RequestParam(value = "coverCode", required = false) String coverCode,
             @RequestParam(value = "cableCode", required = false) String cableCode,
             @RequestParam(value = "deleted", required = false,
                     defaultValue = "false") Boolean deleted) {

        LOGGER.info("Http request, GET /api/recipes");
        List<RecipeInfo> recipes = productService.findRecipes(productCode, panelCode, coverCode, cableCode, deleted);

        return new ResponseEntity<>(recipes, HttpStatus.OK);
    }

    @GetMapping("/recipes/{recipeId}")
    @Operation(summary = "Find recipe by Id;")
    public ResponseEntity<RecipeInfo> findRecipeById(@PathVariable("recipeId") int id) {

        LOGGER.info("Http request, GET /api/recipes/recipeId " + id);
        RecipeInfo info = productService.findRecipeInfoById(id);

        return new ResponseEntity<>(info, HttpStatus.OK);
    }

    @DeleteMapping("/recipes/{recipeId}")
    @Operation(summary = "Soft delete recipe by id")
    public ResponseEntity<Void> deleteRecipe(@PathVariable("recipeId") int id) {

        LOGGER.info("Http request, DELETE /api/recipeId " + id);
        productService.deleteRecipe(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/recipes/{recipesId}")
    @Operation(summary = "Modify recipe datas")
    public ResponseEntity<RecipeInfo> modifiyRecipe(@PathVariable("recipesId") int id, @Valid @RequestBody
            RecipeModifyCommand command) {

        LOGGER.info("Http request, PUT /api/recipeId " + id + "body :" + command);
        RecipeInfo recipeInfo = productService.modifyRecipe(id, command);

        return new ResponseEntity<>(recipeInfo, HttpStatus.OK);
    }

    @PostMapping("/products")
    @Operation(summary = "Create new product")
    public ResponseEntity<ProductInfo> createProduct(@Valid @RequestBody ProductCreateCommand command) {

        LOGGER.info("Http request, POST /api/products, body: " + command.toString());
        ProductInfo info = productService.createProduct(command);

        return new ResponseEntity<>(info, HttpStatus.CREATED);
    }

    @GetMapping("/products")
    @Operation(summary = "List products by machine number, product code, panel id, panel package lot, cover package lot," +
            "panel package lot, cable package lot.Delete parameter shows the deleted entities too.")
    public ResponseEntity<List<ProductInfo>>
    findProducts(@RequestParam(value = "machineName", required = false) String machineName,
                 @RequestParam(value = "productCode", required = false) String productCode,
                 @RequestParam(value = "panelid", required = false) String panelId,
                 @RequestParam(value = "panelLot", required = false) String panelLot,
                 @RequestParam(value = "coverLot", required = false) String coverLot,
                 @RequestParam(value = "cableLot", required = false) String cableLot,
                 @RequestParam(value = "deletedProduct", required = false, defaultValue = "false")
                         Boolean deleted) {

        LOGGER.info("Http request, GET /api/products");
        List<ProductInfo> products = productService.findProducts(machineName, productCode, panelId, panelLot, coverLot,
                cableLot, deleted);

        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
