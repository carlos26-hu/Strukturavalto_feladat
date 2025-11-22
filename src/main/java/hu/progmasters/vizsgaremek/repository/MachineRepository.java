package hu.progmasters.vizsgaremek.repository;

import hu.progmasters.vizsgaremek.domain.Machine;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class MachineRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Machine createMachine(Machine machine) {
        entityManager.persist(machine);

        return machine;
    }

    public Optional<Machine> checkMachineNumber(String machineNumber) {

        TypedQuery<Machine> query = entityManager.createQuery("SELECT m FROM Machine m WHERE" +
                " m.machineNumber = :machineParam", Machine.class);

        query.setParameter("machineParam", machineNumber);
        Machine machine = query.getResultList().stream().findFirst().orElse(null);

        return Optional.ofNullable(machine);
    }

    public List<Machine> findMachines(String machineNumber, String machineType) {

        String query = "SELECT m FROM Machine m WHERE "
                + "(:numberParam is NULL OR m.machineNumber LIKE :numberParam) AND "
                + "(:typeParam IS NULL OR m.machineType LIKE :typeParam) ";

        if (machineNumber != null) {
            machineNumber = "%" + machineNumber + "%";
        }
        if (machineType != null) {
            machineType = "%" + machineType + "%";
        }

        TypedQuery<Machine> machines = entityManager.createQuery(query, Machine.class);
        machines.setParameter("numberParam", machineNumber);
        machines.setParameter("typeParam", machineType);

        return machines.getResultList();
    }

    public Optional<Machine> findMachineById(int id) {
        return Optional.ofNullable(entityManager.find(Machine.class, id));
    }
}

