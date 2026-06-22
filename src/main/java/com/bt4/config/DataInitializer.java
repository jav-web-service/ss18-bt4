package com.bt4.config;

import com.bt4.model.Role;
import com.bt4.model.User;
import com.bt4.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User("admin", passwordEncoder.encode("admin123"), Role.ADMIN);
            User staff = new User("staff", passwordEncoder.encode("staff123"), Role.STAFF);
            User customer = new User("customer", passwordEncoder.encode("customer123"), Role.CUSTOMER);

            userRepository.save(admin);
            userRepository.save(staff);
            userRepository.save(customer);

            System.out.println("Initialized default users: admin/admin123, staff/staff123, customer/customer123");
        }
    }
}
