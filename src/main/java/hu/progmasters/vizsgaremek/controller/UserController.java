package hu.progmasters.vizsgaremek.controller;

import hu.progmasters.vizsgaremek.dto.UserCreateCommand;
import hu.progmasters.vizsgaremek.dto.UserModifyNameCommand;
import hu.progmasters.vizsgaremek.dto.infos.UserInfo;
import hu.progmasters.vizsgaremek.service.UserService;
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
@RequestMapping("/api/users")
@Tag(name = "Operation on users")
public class UserController {

    private final UserService userService;
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Create new user")
    public ResponseEntity<UserInfo> createUser(@Valid @RequestBody UserCreateCommand command) {

        LOGGER.info("Http request, POST /api/users, body: " + command.toString());
        UserInfo info = userService.createUser(command);

        return new ResponseEntity<>(info, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "List users by part of name, taxnumber, place of birth. Delete parameter shows the" +
            " deleted entities too ")
    public ResponseEntity<List<UserInfo>> findUsers
            (@RequestParam(value = "name", required = false) String name,
             @RequestParam(value = "taxNumber", required = false) String taxNumber,
             @RequestParam(value = "placeOfBirth", required = false) String placeOfBirth,
             @RequestParam(value = "deletedUser", required = false, defaultValue = "false") Boolean deletedUser) {

        LOGGER.info("Http request, GET /api/users");
        List<UserInfo> users = userService.findUsers(name, taxNumber, placeOfBirth, deletedUser);

        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Find user by id")
    public ResponseEntity<UserInfo> findUserById(@PathVariable("userId") int id) {

        LOGGER.info("Http request, GET /api/users/userId " + id);
        UserInfo info = userService.findUserInfoById(id);

        return new ResponseEntity<>(info, HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "Soft delete user by id")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") int id) {

        LOGGER.info("Http request, DELETE /api/users/userId " + id);
        userService.deleteUser(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{userId}")
    @Operation(summary = "Modify user name")
    public ResponseEntity<UserInfo> modifiyUserName(@PathVariable("userId") int id,
                                                    @Valid @RequestBody UserModifyNameCommand command) {

        LOGGER.info("Http request, PUT /api/users/userId " + id + "body :" + command);
        UserInfo userInfo = userService.modifyUserName(id, command);

        return new ResponseEntity<>(userInfo, HttpStatus.OK);
    }
}
