package Client.Controller;

import Client.Dto.UserReponse;
import Client.Enum.Role;
import Client.Mapper.UserMapper;
import Client.Repository.UserRepository;
import Client.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @PutMapping("/{id}/role")
    public ResponseEntity<String> setRole(
            @PathVariable Long id,
            @RequestParam Role role
    ) {
        userService.setRole(role, id);
        return ResponseEntity.ok("Set role successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserReponse> getUser(@PathVariable Long id) {
        UserReponse response = userService.getUser(id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/all")
    public ResponseEntity<List<UserReponse>> getUser() {
        List<UserReponse>a=userRepository.findAll().stream().map(UserMapper::toReponse).toList();
        return ResponseEntity.ok(a);
    }
}