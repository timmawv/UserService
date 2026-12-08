package avlyakulov.timur.userservice.service;

import avlyakulov.timur.userservice.dto.UserDto;
import avlyakulov.timur.userservice.entity.User;
import avlyakulov.timur.userservice.entity.UserStatus;
import avlyakulov.timur.userservice.mapper.UserMapper;
import avlyakulov.timur.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Transactional(readOnly = true)
    public List<UserDto> getUsers() {
        List<User> users = userRepository.findAllWithPosts();
        userRepository.findAllWithGroups();
        return userMapper.toUserDtos(users);
    }

    @Transactional
    public void saveUser() {
        User user = new User();
        user.setUserStatus(UserStatus.GROUP);
        user.setEmail("test@gmail.com");
        userRepository.save(user);
    }
}
