package Client.Entity;

import Client.Enum.Role;
import Client.Enum.UserStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@RequiredArgsConstructor

@AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String username;
    private String password;
    private Role role;
    private UserStatus userStatus=UserStatus.ACTIVE;

}
