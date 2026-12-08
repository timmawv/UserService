package avlyakulov.timur.userservice.dto;

import avlyakulov.timur.userservice.entity.UserStatus;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private Long id;
    private String email;
    private UserStatus userStatus;
    private List<PostDto> posts;
    private List<GroupDto> groups;
}
