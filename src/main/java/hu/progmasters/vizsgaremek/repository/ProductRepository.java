package hu.progmasters.vizsgaremek.repository;

import hu.progmasters.vizsgaremek.domain.Product;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    @PersistenceContext
    EntityManager entityManager;

    public Product createProduct(Product productToSave) {
        entityManager.persist(productToSave);

        return productToSave;
    }


    public List<Product> findProducts(String machineName, String productCode, String panelId, String panelLot,
                                      String coverLot, String cableLot, Boolean deleted) {

        String query = "SELECT p FROM Product p WHERE " +
                " (:machineName IS NULL OR p.machine.machineNumber = :machineName) AND " +
                " (:productCode IS NULL OR p.recipe.productCode = :productCode) AND " +
                " (:panelId IS NULL OR p.panelId = :panelId) AND " +
                " (:panelLot IS NULL OR p.panelLot = :panelLot) AND " +
                " (:coverLot IS NULL OR p.coverLot = :coverLot) AND " +
                " (:cableLot IS NULL OR p.cableLot = :cableLot) ";

        if (!deleted) {
            query += " AND (p.deleted = false) ";
        }

        TypedQuery<Product> products = entityManager.createQuery(query, Product.class);

        products.setParameter("machineName", machineName);
        products.setParameter("productCode", productCode);
        products.setParameter("panelId", panelId);
        products.setParameter("panelLot", panelLot);
        products.setParameter("coverLot", coverLot);
        products.setParameter("cableLot", cableLot);

        return products.getResultList();
    }

    public Optional<Product> findProductsById(int id) {
        return Optional.ofNullable(entityManager.find(Product.class, id));
    }

    public Optional<Product> findProductsByPanelID(String panelId) {

        TypedQuery<Product> query = entityManager.createQuery("SELECT p FROM Product p WHERE p.panelId = :panelParam ", Product.class);

        query.setParameter("panelParam", panelId);

        return query.getResultList().stream().findFirst();
    }
}
