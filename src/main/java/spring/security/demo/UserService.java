package spring.security.demo;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService{

    @Autowired
    private UserRepository userRepository;

    // We're fetching the user using the below method from the database
    public UserEntity getUserFromUsername(String username){
        return userRepository.findByUsernameAndIsActive(username, true)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    // Now we have to pass that user to the UserDetails object and we are returning it in the below method
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity user = getUserFromUsername(username);
        
        return User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .authorities(Collections.emptyList())
            .build();
    }

}
