package hu.progmasters.vizsgaremek.repository;

import hu.progmasters.vizsgaremek.domain.MachineStatus;
import hu.progmasters.vizsgaremek.domain.enums.StatusType;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class MachineStatusRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public MachineStatus createStatus(MachineStatus status) {
        entityManager.persist(status);

        return status;
    }

    public Optional<MachineStatus> findLastStatus(Integer machineId) {

        String query = "SELECT s FROM MachineStatus s WHERE s.machine.id = :machineParam AND s.active = true";

        TypedQuery<MachineStatus> machineStatus = entityManager.createQuery(query, MachineStatus.class);
        machineStatus.setParameter("machineParam", machineId);

        return Optional.ofNullable(machineStatus.getSingleResult());
    }

    public List<MachineStatus> findByStatus(StatusType statusType) {

        String query = "SELECT s FROM MachineStatus s WHERE s.active = true AND " +
                "(:statusParam IS NULL OR s.statusType = :statusParam)";

        TypedQuery<MachineStatus> machines = entityManager.createQuery(query, MachineStatus.class);
        machines.setParameter("statusParam", statusType);

        return machines.getResultList();
    }

    public MachineStatus findById(Integer machineStatusId) {
        return entityManager.find(MachineStatus.class, machineStatusId);
    }
}
