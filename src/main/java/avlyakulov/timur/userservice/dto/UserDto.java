package avlyakulov.timur.userservice.dto;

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
    private List<PostDto> posts;
    private List<GroupDto> groups;
}
