package com.ecomapp.ecomapp.cmdrunner;

import com.ecomapp.ecomapp.entity.User;
import com.ecomapp.ecomapp.enums.Role;
import com.ecomapp.ecomapp.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CreateAdminCmd {
    @Bean
    public CommandLineRunner createAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
           if(userRepository.findByUserName("Admin") == null){
               User admin = new User();
               admin.setUserName("Admin");
               admin.setPassword(passwordEncoder.encode("123"));
               admin.setRoles(Role.ADMIN);
               admin.setActive(true);
               userRepository.save(admin);
               log.info("Admin user Created");
           }
        };
    }
}
