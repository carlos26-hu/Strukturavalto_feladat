package hu.progmasters.vizsgaremek.repository;

import hu.progmasters.vizsgaremek.domain.User;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public User createUser(User user) {
        entityManager.persist(user);

        return user;
    }

    public Optional<User> checkCardNumber(String taxCardNumber) {

        TypedQuery<User> query = entityManager.createQuery("SELECT u FROM User u WHERE" +
                " u.taxNumber = :taxParam", User.class);

        query.setParameter("taxParam", taxCardNumber);

        return query.getResultList().stream().findFirst();
    }

    public List<User> findUsers(String name, String taxNumber, String placeOfBirth, boolean deletedUser) {

        if (name != null) {
            name = "%" + name + "%";
        }

        String query = "SELECT u FROM User u WHERE "
                + "(:nameParam IS NULL OR u.userName LIKE :nameParam) AND "
                + "(:taxParam IS NULL OR u.taxNumber = :taxParam) AND "
                + "(:placeParam IS NULL OR u.placeOfBirth = :placeParam) ";

        if (!deletedUser) {
            query += " AND (u.deleted = false) ";
        }

        TypedQuery<User> users = entityManager.createQuery(query, User.class);
        users.setParameter("nameParam", name);
        users.setParameter("taxParam", taxNumber);
        users.setParameter("placeParam", placeOfBirth);

        return users.getResultList();
    }

    public Optional<User> findUserById(int id) {
        return Optional.ofNullable(entityManager.find(User.class, id));
    }

    public void deleteUser(User user) {
        user.setDeleted(true);
    }
}
