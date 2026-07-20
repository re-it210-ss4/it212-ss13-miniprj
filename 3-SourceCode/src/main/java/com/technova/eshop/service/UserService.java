package com.technova.eshop.service;

import com.technova.eshop.entity.Role;
import com.technova.eshop.entity.User;
import com.technova.eshop.exception.BadRequestException;
import com.technova.eshop.exception.ResourceNotFoundException;
import com.technova.eshop.repository.RoleRepository;
import com.technova.eshop.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public User assignRoleToUser(Long userId, String roleName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng có ID: " + userId));

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new BadRequestException("Không tìm thấy vai trò: " + roleName));

        user.getRoles().add(role);
        return userRepository.save(user);
    }
}
