package hu.progmasters.vizsgaremek.service;

import hu.progmasters.vizsgaremek.domain.User;
import hu.progmasters.vizsgaremek.dto.UserCreateCommand;
import hu.progmasters.vizsgaremek.dto.UserModifyNameCommand;
import hu.progmasters.vizsgaremek.dto.infos.UserInfo;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.FoundUserException;
import hu.progmasters.vizsgaremek.exceptionhandling.exceptions.UserNotFoundException;
import hu.progmasters.vizsgaremek.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserService(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    public UserInfo createUser(UserCreateCommand command) {

        Optional<User> user = userRepository.checkCardNumber(command.getTaxNumber());

        if (user.isPresent()) {
            throw new FoundUserException(user.get());
        }
        User savedUser = userRepository.createUser(modelMapper.map(command, User.class));

        return modelMapper.map(savedUser, UserInfo.class);
    }

    public List<UserInfo> findUsers(String name, String taxNumber, String placeOfBirth, boolean deletedUser) {

        List<User> users = userRepository.findUsers(name, taxNumber, placeOfBirth, deletedUser);

        return users.stream()
                .map(this::mapToUserInfo)
                .collect(Collectors.toList());
    }


    public User findUserById(int id) {

        Optional<User> userById = userRepository.findUserById(id);

        if (userById.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        return userById.get();
    }

    public UserInfo findUserInfoById(int id) {
        return modelMapper.map(findUserById(id), UserInfo.class);
    }

    public void deleteUser(int id) {

        Optional<User> userById = userRepository.findUserById(id);

        if (userById.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteUser(userById.get());
    }

    public UserInfo modifyUserName(int id, UserModifyNameCommand command) {

        Optional<User> userById = userRepository.findUserById(id);

        if (userById.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        User user = userById.get();
        user.setUserName(command.getName());

        return modelMapper.map(user, UserInfo.class);
    }

    private UserInfo mapToUserInfo(User user) {
        return modelMapper.map(user, UserInfo.class);
    }
}
