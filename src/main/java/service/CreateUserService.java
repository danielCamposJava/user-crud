package Service;

import dto.UserResponse;
import dtos.CreateUserRequest;
import dtos.CreateUserResponse;
import entity.User;
import repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateUserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse create(dtos.UserRequest request) {

        if (repository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .build();

        User savedUser = repository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    public List<UserResponse> findAll() {
        return repository
                .findAll()
                .stream()
                .map(user -> new CreateUserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                ))
                .toList();
    }

    public UserResponse findByid(UUID id){
        User user = repository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));

        return  new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public  void delete(UUID id){

        if(!repository.existsById(id)){

            throw new RuntimeException("User not found");
        }
        repository.deleteById(id);
    }

}