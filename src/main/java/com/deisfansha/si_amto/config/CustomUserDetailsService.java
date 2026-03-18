package com.deisfansha.si_amto.config;

import com.deisfansha.si_amto.model.RoleUsers;
import com.deisfansha.si_amto.model.User;
import com.deisfansha.si_amto.repository.RoleUsersRepository;
import com.deisfansha.si_amto.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepo;
    private final RoleUsersRepository roleUsersRepo;

    @Override
    public UserDetails loadUserByUsername(String username) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        List<RoleUsers> roleUsers = roleUsersRepo.findByUserAndActiveTrue(user);

        return new CustomUserDetails(user, roleUsers);
    }
}
