package ir.maktabsharif.CW11dec.sevice;

import ir.maktabsharif.CW11dec.dto.AuthRequest;
import ir.maktabsharif.CW11dec.dto.AuthResponse;
import ir.maktabsharif.CW11dec.dto.RegisterDto;
import ir.maktabsharif.CW11dec.model.Role;
import ir.maktabsharif.CW11dec.model.User;
import ir.maktabsharif.CW11dec.repository.UserRepository;
import ir.maktabsharif.CW11dec.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager auth;
    private final JWTUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager auth, JWTUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.auth = auth;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        Authentication authenticate = auth.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password())
        );
        User user = userRepository.findByUsername(authenticate.getName())
                .orElseThrow(() -> new UsernameNotFoundException("username does not exist!!!"));

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().toString());
        return new AuthResponse(token);
    }

    @Override
    public RegisterDto register(RegisterDto registerDto) {
        User user = User.builder()
                .username(registerDto.username())
                .password(passwordEncoder.encode(registerDto.password()))
                .role(Role.ROLE_AUTHOR)
                .build();

        User savedUser = userRepository.save(user);
        return new RegisterDto(savedUser.getUsername(), savedUser.getPassword());

    }

    @Override
    public boolean isExistByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public Optional<User> findByUserName(String username) {

        return userRepository.findByUsername(username);

    }
}
