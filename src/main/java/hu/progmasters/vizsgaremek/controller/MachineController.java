
package hu.progmasters.vizsgaremek.controller;

import hu.progmasters.vizsgaremek.domain.enums.StatusType;
import hu.progmasters.vizsgaremek.dto.MachineCreateCommand;
import hu.progmasters.vizsgaremek.dto.MachineStatusCreateCommand;
import hu.progmasters.vizsgaremek.dto.infos.MachineInfo;
import hu.progmasters.vizsgaremek.dto.infos.MachineStatusInfo;
import hu.progmasters.vizsgaremek.service.MachineService;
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
@Tag(name = "Operation on machines and status of machines")
public class MachineController {

    private final MachineService machineService;
    private static final Logger LOGGER = LoggerFactory.getLogger(MachineController.class);

    @Autowired
    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    @PostMapping("/machines")
    @Operation(summary = "Create new machine")
    public ResponseEntity<MachineInfo> createMachine(@Valid @RequestBody MachineCreateCommand command) {

        LOGGER.info("Http request, POST /api/machines, body: " + command.toString());
        MachineInfo saved = machineService.createMachine(command);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/machines")
    @Operation(summary = "List machines by part of number,part of type")
    public ResponseEntity<List<MachineInfo>> findMachines(
            @RequestParam(value = "machineNumber", required = false) String machineNumber,
            @RequestParam(value = "machineType", required = false) String machineType) {

        LOGGER.info("Http request, GET /api/machines ");
        List<MachineInfo> machines = machineService.findMachines(machineNumber, machineType);

        return new ResponseEntity<>(machines, HttpStatus.OK);
    }

    @GetMapping("/machines/{machineId}")
    @Operation(summary = "Find machine by Id")
    public ResponseEntity<MachineInfo> findMachineById(@PathVariable("machineId") int id) {

        LOGGER.info("Http request, GET /api/machines/machineId " + id);
        MachineInfo saved = machineService.findMachineInfoById(id);

        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @GetMapping("/status")
    @Operation(summary = "List machine by actual status")
    public ResponseEntity<List<MachineStatusInfo>> findMachinesByStatus(
            @RequestParam(value = "machineStatus", required = false) StatusType machineStatus) {

        LOGGER.info("Http request, GET /api/status ");
        List<MachineStatusInfo> machineStatusInfos = machineService.findMachineByStatus(machineStatus);

        return new ResponseEntity<>(machineStatusInfos, HttpStatus.OK);
    }

    @PutMapping("/status/{machineId}")
    @Operation(summary = "Change machine status")
    public ResponseEntity<MachineStatusInfo> modifyStatus(@PathVariable("machineId") int id,
                                                          @Valid @RequestBody MachineStatusCreateCommand command) {
        LOGGER.info("Http request, PUT /api/status/machineId " + id + "body :" + command);
        MachineStatusInfo machineStatusInfo = machineService.modifyStatus(id, command);

        return new ResponseEntity<>(machineStatusInfo, HttpStatus.OK);
    }
}

