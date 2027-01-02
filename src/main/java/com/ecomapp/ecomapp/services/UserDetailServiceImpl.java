package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.entity.CustomUserDetails;
import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.enums.Permission;
import com.ecomapp.ecomapp.enums.Role;
import com.ecomapp.ecomapp.repositories.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailServiceImpl implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username);
        if(user != null){
            Role role = user.getRoles();
            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("ROLE_"+ role.name()));
            for(Permission permission: role.getPermissions()){
                authorities.add(
                        new SimpleGrantedAuthority(permission.name())
                );
            }
//            return org.springframework.security.core.userdetails.User.builder().
//                    username(user.getUserName()).
//                    password(user.getPassword()).
//                    authorities(authorities).
//                    build();
            return new CustomUserDetails(user.getId(), user.getUserName(), user.getPassword(), authorities);
        }throw new UsernameNotFoundException("User name Not found: "+ username);
    }
}
