package hu.progmasters.vizsgaremek.repository;

import hu.progmasters.vizsgaremek.domain.Recipe;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class RecipeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Recipe createRecipe(Recipe recipeToSave) {
        entityManager.persist(recipeToSave);

        return recipeToSave;
    }

    public Optional<Recipe> checkRecipe(String productCode) {

        TypedQuery<Recipe> query = entityManager.createQuery("SELECT r FROM Recipe r WHERE" +
                " r.productCode = :productParam", Recipe.class);

        query.setParameter("productParam", productCode);

        return query.getResultList().stream().findFirst();
    }


    public List<Recipe> findRecipes(String productCode, String panelCode, String coverCode, String cableCode, Boolean deleted) {

        String query = "SELECT r FROM Recipe r WHERE "
                + "(:productParam is NULL OR r.productCode = :productParam) AND "
                + "(:panelParam IS NULL OR r.panelCode = :panelParam) AND "
                + "(:coverParam IS NULL OR r.coverCode = :coverParam) AND "
                + "(:cableParam IS NULL OR r.cableCode LIKE :cableParam) ";

        if (!deleted) {
            query += " AND (r.deleted = false) ";
        }
        if (cableCode != null) {
            cableCode = "%" + cableCode + "%";
        }

        TypedQuery<Recipe> recipes = entityManager.createQuery(query, Recipe.class);
        recipes.setParameter("productParam", productCode);
        recipes.setParameter("panelParam", panelCode);
        recipes.setParameter("coverParam", coverCode);
        recipes.setParameter("cableParam", cableCode);

        return recipes.getResultList();
    }

    public Optional<Recipe> findRecipeById(int id) {
        return Optional.ofNullable(entityManager.find(Recipe.class, id));
    }

    public void deleteRecipe(Recipe recipe) {
        recipe.setDeleted(true);
    }
}
