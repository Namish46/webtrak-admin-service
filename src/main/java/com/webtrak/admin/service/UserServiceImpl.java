package com.webtrak.admin.service;

import com.webtrak.admin.dto.CreateUserDTO;
import com.webtrak.admin.model.Role;
import com.webtrak.admin.model.RoleType;
import com.webtrak.admin.model.User;
import com.webtrak.admin.repository.RoleRepository;
import com.webtrak.admin.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Hardcoded admin password for testing
    private final String ADMIN_PASSWORD = "admin123";

    @Override
    @Transactional
    public User createUser(CreateUserDTO dto, String adminPassword) {

        // 1️⃣ Check admin password
        if (!ADMIN_PASSWORD.equals(adminPassword)) {
            throw new RuntimeException("Unauthorized: Invalid admin password");
        }

        // 2️⃣ Check if email exists
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // 3️⃣ Check if employeeId exists
        if (dto.getEmployeeId() != null && userRepository.findByEmployeeId(dto.getEmployeeId()).isPresent()) {
            throw new RuntimeException("Employee ID already exists");
        }

        // 4️⃣ Create user entity
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setEmployeeId(dto.getEmployeeId());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setUserType(dto.getUserType());
        user.setStatus(dto.getStatus());

        // 5️⃣ Hash default password
        user.setPassword(passwordEncoder.encode("password123"));

        // 6️⃣ Assign default role ROLE_EMPLOYEE
        Role defaultRole = roleRepository.findByRoleName(RoleType.ROLE_EMPLOYEE)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setRoleName(RoleType.ROLE_EMPLOYEE);
                    return roleRepository.save(role);
                });

        Set<Role> roles = new HashSet<>();
        roles.add(defaultRole);
        user.setRoles(roles);

        // 7️⃣ Save user
        return userRepository.save(user);
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User getUserByEmployeeId(String employeeId) {
        return userRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
