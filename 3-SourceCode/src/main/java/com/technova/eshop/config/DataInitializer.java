package com.technova.eshop.config;

import com.technova.eshop.entity.Product;
import com.technova.eshop.entity.Role;
import com.technova.eshop.entity.User;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.repository.RoleRepository;
import com.technova.eshop.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            UserRepository userRepository,
            RoleRepository roleRepository,
            ProductRepository productRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Khởi tạo danh sách vai trò hệ thống
        Role customerRole = initRole("ROLE_CUSTOMER");
        Role staffRole = initRole("ROLE_STAFF");
        Role managerRole = initRole("ROLE_MANAGER");

        // 2. Khởi tạo tài khoản người dùng mẫu
        if (!userRepository.existsByUsername("manager")) {
            Set<Role> roles = new HashSet<>();
            roles.add(managerRole);
            User manager = User.builder()
                    .username("manager")
                    .password(passwordEncoder.encode("password"))
                    .email("manager@technova.com")
                    .fullName("Nguyễn Văn Quản Lý")
                    .roles(roles)
                    .build();
            userRepository.save(manager);
        }

        if (!userRepository.existsByUsername("staff")) {
            Set<Role> roles = new HashSet<>();
            roles.add(staffRole);
            User staff = User.builder()
                    .username("staff")
                    .password(passwordEncoder.encode("password"))
                    .email("staff@technova.com")
                    .fullName("Trần Văn Kho")
                    .roles(roles)
                    .build();
            userRepository.save(staff);
        }

        if (!userRepository.existsByUsername("customer")) {
            Set<Role> roles = new HashSet<>();
            roles.add(customerRole);
            User customer = User.builder()
                    .username("customer")
                    .password(passwordEncoder.encode("password"))
                    .email("customer@gmail.com")
                    .fullName("Lê Văn Khách Hàng")
                    .roles(roles)
                    .build();
            userRepository.save(customer);
        }

        // 3. Khởi tạo danh mục sản phẩm điện thoại & laptop mẫu
        if (productRepository.count() == 0) {
            Product iphone = Product.builder()
                    .name("iPhone 15 Pro Max VN/A")
                    .description("Apple iPhone 15 Pro Max 256GB - Chính hãng VN/A Titanium")
                    .price(new BigDecimal("30000000.00"))
                    .stock(50)
                    .build();
            productRepository.save(iphone);

            Product macbook = Product.builder()
                    .name("MacBook Pro M3 Pro")
                    .description("Apple MacBook Pro 14 inch chip M3 Pro 18GB RAM - 512GB SSD")
                    .price(new BigDecimal("45000000.00"))
                    .stock(30)
                    .build();
            productRepository.save(macbook);
        }
    }

    private Role initRole(String name) {
        return roleRepository.findByName(name)
                .orElseGet(() -> roleRepository.save(Role.builder().name(name).build()));
    }
}
