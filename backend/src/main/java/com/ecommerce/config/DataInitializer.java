package com.ecommerce.config;

import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample users
        if (userRepository.count() == 0) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setEmail("admin@ecommerce.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setFirstName("Admin");
            adminUser.setLastName("User");
            adminUser.setRole(User.Role.ADMIN);
            adminUser.setEnabled(true);
            userRepository.save(adminUser);

            User regularUser = new User();
            regularUser.setUsername("user");
            regularUser.setEmail("user@ecommerce.com");
            regularUser.setPassword(passwordEncoder.encode("user123"));
            regularUser.setFirstName("Regular");
            regularUser.setLastName("User");
            regularUser.setRole(User.Role.USER);
            regularUser.setEnabled(true);
            userRepository.save(regularUser);
        }

        // Initialize sample products
        if (productRepository.count() == 0) {
            Product product1 = new Product();
            product1.setName("Premium Wireless Headphones");
            product1.setDescription("High-quality wireless headphones with noise cancellation");
            product1.setPrice(new BigDecimal("199.99"));
            product1.setStockQuantity(50);
            product1.setCategory(Product.Category.ELECTRONICS);
            product1.setActive(true);
            product1.setImageUrl("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&h=500&fit=crop");
            productRepository.save(product1);

            Product product2 = new Product();
            product2.setName("Smart Fitness Watch");
            product2.setDescription("Advanced fitness tracking with heart rate monitor");
            product2.setPrice(new BigDecimal("299.99"));
            product2.setStockQuantity(30);
            product2.setCategory(Product.Category.ELECTRONICS);
            product2.setActive(true);
            product2.setImageUrl("https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500&h=500&fit=crop");
            productRepository.save(product2);

            Product product3 = new Product();
            product3.setName("Designer Leather Bag");
            product3.setDescription("Premium leather handbag with elegant design");
            product3.setPrice(new BigDecimal("159.99"));
            product3.setStockQuantity(25);
            product3.setCategory(Product.Category.CLOTHING);
            product3.setActive(true);
            product3.setImageUrl("https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=500&h=500&fit=crop");
            productRepository.save(product3);

            Product product4 = new Product();
            product4.setName("Organic Coffee Beans");
            product4.setDescription("Premium organic coffee beans from high-altitude farms");
            product4.setPrice(new BigDecimal("24.99"));
            product4.setStockQuantity(100);
            product4.setCategory(Product.Category.OTHER);
            product4.setActive(true);
            product4.setImageUrl("https://images.unsplash.com/photo-1559056199-641a0ac8b55e?w=500&h=500&fit=crop");
            productRepository.save(product4);
        }

        System.out.println("✅ Sample data initialized successfully!");
        System.out.println("👤 Users created: admin/admin123, user/user123");
        System.out.println("📦 Products created: 4 sample products");
    }
}
