package com.deisfansha.si_amto.config;

import com.deisfansha.si_amto.model.RoleUsers;
import com.deisfansha.si_amto.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {
    private final User user;
    private final List<RoleUsers> roleUsers;

    public CustomUserDetails(User user, List<RoleUsers> roleUsers) {
        this.user = user;
        this.roleUsers = roleUsers;
    }

    @Override
    public Collection<? extends GrantedAuthority>  getAuthorities() {
        return roleUsers.stream()
                .filter(RoleUsers::getActive)
                .map(ru -> new SimpleGrantedAuthority(
                        ru.getRole().getName() + "_" + ru.getMajor().getId()
                ))
                .collect(Collectors.toList());
    }

    public List<String> getMajors() {
        return roleUsers.stream()
                .filter(RoleUsers::getActive)
                .map(ru -> ru.getMajor().getName())
                .distinct()
                .collect(Collectors.toList());
    }



    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // lainnya true aja dulu
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}
