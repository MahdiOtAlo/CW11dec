package ir.maktabsharif.CW11dec.sevice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserService userService;

    @Autowired
    public CustomUserDetailsService(@Lazy UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (!userService.isExistByUsername(username)) {
            throw new UsernameNotFoundException("Username does not Exist!!! ");
        }
        ir.maktabsharif.CW11dec.model.User foundedUser = userService.findByUserName(username).get();
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(foundedUser.getRole().name()));
        return new User(foundedUser.getUsername()
                , foundedUser.getPassword(),
                true
                , true
                , true
                , true
                , authorities);
    }
}
