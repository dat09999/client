package Client.Service.impl;

import Client.Dto.UserReponse;
import Client.Entity.User;
import Client.Enum.Role;
import Client.Repository.UserRepository;
import Client.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
private final UserRepository userRepository;
    @Override
    public void setRole(Role role,Long id) {

        User a=userRepository.findById(id).orElseThrow(()->new RuntimeException("ko co"));
        a.setRole(role);
        userRepository.save(a);
    }

    @Override
    public UserReponse getUser(Long id) {
        User a=userRepository.findById(id).orElseThrow(()->new RuntimeException("ko co"));
        return UserReponse.builder().id(a.getId()).username(a.getUsername()).password(a.getPassword())
                .role(a.getRole())
                .build();



    }
}
