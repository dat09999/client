package Client.Dto;

import Client.Enum.Role;
import Client.Enum.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@AllArgsConstructor
@Getter
@Setter
public class UserReponse {
    private Long id;
    private String username;
    private String password;
    private Role role  ;
    private UserStatus userStatus;
}
