package hu.progmasters.vizsgaremek.service;

import hu.progmasters.vizsgaremek.domain.User;
import hu.progmasters.vizsgaremek.dto.UserCreateCommand;
import hu.progmasters.vizsgaremek.dto.UserModifyNameCommand;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.FoundUserException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.UserNotFoundException;
import hu.progmasters.vizsgaremek.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void test_User_Create_ExistUser() {

        User user = new User(1, "Bob", "123456", "bp",
                LocalDate.of(2000, 1, 1), false);

        when(userRepository.checkCardNumber(any())).thenReturn(Optional.of(user));

        assertThrows(FoundUserException.class, () -> userService.createUser(new UserCreateCommand(
                "Bob", "123456", "bp", LocalDate.of(2000, 1, 1))));
    }

    @Test
    void test_User_ModifyUserName_NotExistUser() {

        when(userRepository.findUserById(1)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.modifyUserName(
                1, new UserModifyNameCommand("Bill")));
    }
}
