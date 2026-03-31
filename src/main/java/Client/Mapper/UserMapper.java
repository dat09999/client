package Client.Mapper;

import Client.Dto.UserReponse;
import Client.Entity.User;

public class UserMapper {
    public static UserReponse toReponse(User user){
        return UserReponse.builder()
                .id(user.getId())
                .role(user.getRole())
                .username(user.getUsername())
                .password(user.getPassword())
                .userStatus(user.getUserStatus())
                .build();

    }
}
