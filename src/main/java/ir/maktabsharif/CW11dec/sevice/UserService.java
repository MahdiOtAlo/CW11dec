package ir.maktabsharif.CW11dec.sevice;


import ir.maktabsharif.CW11dec.dto.AuthRequest;
import ir.maktabsharif.CW11dec.dto.AuthResponse;
import ir.maktabsharif.CW11dec.dto.RegisterDto;
import ir.maktabsharif.CW11dec.model.User;

import java.util.Optional;

public interface UserService {
    AuthResponse login(AuthRequest authRequest);
    RegisterDto register(RegisterDto registerDto);
    boolean isExistByUsername(String username);
    Optional<User> findByUserName(String username);
}
