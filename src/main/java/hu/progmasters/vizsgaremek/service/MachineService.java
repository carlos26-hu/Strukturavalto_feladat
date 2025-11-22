package hu.progmasters.vizsgaremek.service;


import hu.progmasters.vizsgaremek.domain.Machine;
import hu.progmasters.vizsgaremek.domain.MachineStatus;
import hu.progmasters.vizsgaremek.domain.Product;
import hu.progmasters.vizsgaremek.domain.enums.StatusType;
import hu.progmasters.vizsgaremek.dto.MachineCreateCommand;
import hu.progmasters.vizsgaremek.dto.MachineStatusCreateCommand;
import hu.progmasters.vizsgaremek.dto.infos.MachineInfo;
import hu.progmasters.vizsgaremek.dto.infos.MachineStatusInfo;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.MachineFoundException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.MachineNotFoundException;
import hu.progmasters.vizsgaremek.repository.MachineRepository;
import hu.progmasters.vizsgaremek.repository.MachineStatusRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class MachineService {

    private final MachineRepository machineRepository;
    private final MachineStatusRepository machineStatusRepository;
    private final ModelMapper modelMapper;

    public MachineService(MachineRepository machineRepository, MachineStatusRepository machineStatusRepository,
                          ModelMapper modelMapper) {
        this.machineRepository = machineRepository;
        this.machineStatusRepository = machineStatusRepository;
        this.modelMapper = modelMapper;
    }

    @Autowired
    ProductService productService;

    public MachineInfo createMachine(MachineCreateCommand command) {

        Optional<Machine> machinebyId = machineRepository.checkMachineNumber(command.getMachineNumber());

        if (machinebyId.isPresent()) {
            throw new MachineFoundException(machinebyId.get());
        }

        MachineStatus machineStatus = createNewStatus();

        Machine machine = new Machine();
        machine.setMachineNumber(command.getMachineNumber());
        machine.setMachineType(command.getMachineType());
        machine.addStatus(machineStatusRepository.findById(machineStatus.getId()));
        Machine savedmachine = machineRepository.createMachine(machine);

        return modelMapper.map(savedmachine, MachineInfo.class);
    }


    public List<MachineStatusInfo> findMachineByStatus(StatusType statusType) {

        List<MachineStatus> machineStatus = machineStatusRepository.findByStatus(statusType);

        List<MachineStatusInfo> machineStatusInfos = new ArrayList<>();
        for (MachineStatus status : machineStatus) {
            MachineStatusInfo machineStatusInfo = modelMapper.map(status, MachineStatusInfo.class);
            machineStatusInfo.setMachineId(status.getMachine().getId());
            machineStatusInfos.add(machineStatusInfo);
        }
        return machineStatusInfos;
    }


    public List<MachineInfo> findMachines(String machineNumber, String machineType) {

        List<Machine> machines = machineRepository.findMachines(machineNumber, machineType);

        return machines.stream()
                .map(this::mapToInfo)
                .collect(Collectors.toList());
    }

    private MachineInfo mapToInfo(Machine machine) {
        return modelMapper.map(machine, MachineInfo.class);
    }

    public MachineInfo findMachineInfoById(int id) {

        Machine machine = findMachineById(id);

        return mapToInfo(machine);
    }

    public Machine findMachineById(int id) {

        Optional<Machine> machineById = machineRepository.findMachineById(id);

        if (machineById.isEmpty()) {
            throw new MachineNotFoundException(id);
        }
        return machineById.get();
    }

    public MachineStatusInfo modifyStatus(int id, MachineStatusCreateCommand command) {

        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        Machine machine = findMachineById(id);
        Product product = productService.findProductsById(command.getProductId());
        Optional<MachineStatus> lastStatus = machineStatusRepository.findLastStatus(id);

        if (lastStatus.isEmpty()) {
            throw new MachineNotFoundException(id);
        }
        lastStatus.get().setActive(false);
        lastStatus.get().setEndTime(command.getStartTime());

        MachineStatus machineStatus = modelMapper.map(command, MachineStatus.class);
        machineStatus.setMachine(machine);
        machineStatus.setProduct(product);
        machineStatus.setActive(true);

        if (command.getStatusType() == StatusType.ERROR || command.getStatusType() == StatusType.WARNING) {

            product.setDeleted(true);
            String[] station = command.getDescription().split("st");
            machineStatus.setStationNumber(station[1]);
        } else {
            machineStatus.setStationNumber("0");
        }
        MachineStatusInfo statusInfo = modelMapper.map(machineStatusRepository.createStatus(machineStatus), MachineStatusInfo.class);
        statusInfo.setMachineId(machine.getId());
        return statusInfo;
    }

    private MachineStatus createNewStatus() {

        MachineStatus machineStatus = new MachineStatus();

        machineStatus.setStatusType(StatusType.STOP);
        machineStatus.setStationNumber("0");
        machineStatus.setStartTime(Timestamp.from(Instant.now()));
        machineStatus.setEndTime(Timestamp.from(Instant.now()));
        machineStatus.setDescription("Machine created");
        machineStatus.setActive(true);
        machineStatusRepository.createStatus(machineStatus);

        return machineStatus;
    }
}




