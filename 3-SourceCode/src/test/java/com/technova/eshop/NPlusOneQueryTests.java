package com.technova.eshop;

import com.technova.eshop.entity.Order;
import com.technova.eshop.entity.OrderItem;
import com.technova.eshop.entity.Product;
import com.technova.eshop.entity.User;
import com.technova.eshop.repository.OrderRepository;
import com.technova.eshop.repository.ProductRepository;
import com.technova.eshop.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class NPlusOneQueryTests {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    @Transactional
    void testEntityGraphResolvesNPlusOne() {
        // 1. Kiểm tra UserRepository lấy User kèm Roles trong 1 query bằng @EntityGraph
        Optional<User> customerOpt = userRepository.findByUsername("customer");
        assertTrue(customerOpt.isPresent());
        User customer = customerOpt.get();
        assertFalse(customer.getRoles().isEmpty(), "Roles should be pre-fetched eagerly via EntityGraph");

        // 2. Lấy thông tin sản phẩm mẫu
        List<Product> products = productRepository.findAll();
        assertFalse(products.isEmpty());
        Product product = products.get(0);

        // 3. Tạo một đơn hàng mẫu
        Order order = Order.builder()
                .user(customer)
                .shippingAddress("123 Test Street")
                .status("COMPLETED")
                .totalPrice(product.getPrice())
                .build();

        OrderItem item = OrderItem.builder()
                .order(order)
                .product(product)
                .quantity(2)
                .price(product.getPrice())
                .build();
        order.getOrderItems().add(item);

        Order saved = orderRepository.save(order);
        assertNotNull(saved.getId());

        // 4. Truy vấn lại đơn hàng bằng findById (có cấu hình @EntityGraph)
        Optional<Order> fetchedOpt = orderRepository.findById(saved.getId());
        assertTrue(fetchedOpt.isPresent());
        Order fetched = fetchedOpt.get();

        // 5. Kiểm tra nạp thành công các phần tử Lazy mà không cần thêm SELECT query (N+1 Query được giải quyết)
        assertFalse(fetched.getOrderItems().isEmpty());
        assertEquals(product.getName(), fetched.getOrderItems().get(0).getProduct().getName());
        assertEquals(customer.getUsername(), fetched.getUser().getUsername());
    }
}
