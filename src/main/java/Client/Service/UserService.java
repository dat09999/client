package Client.Service;

import Client.Dto.UserReponse;
import Client.Enum.Role;

public interface UserService {
    public void setRole(Role role,Long id);
    public UserReponse getUser(Long id);
}
