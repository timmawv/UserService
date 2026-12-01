package avlyakulov.timur.userservice.mapper;

import avlyakulov.timur.userservice.dto.UserDto;
import avlyakulov.timur.userservice.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

    UserDto toUserDto(User user);

    List<UserDto> toUserDtos(List<User> users);
}
