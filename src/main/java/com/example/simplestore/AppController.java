package com.example.simplestore;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AppController {

    private final ProductRepository productRepo;
    private final UserRepository userRepo;
    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;

    public AppController(
        ProductRepository productRepo, 
        UserRepository userRepo, 
        OrderRepository orderRepo,
        OrderItemRepository orderItemRepo
    ) {
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return productRepo.findAll();
    }

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            return "Email already exists!";
        }
        userRepo.save(user);
        return "SUCCESS";
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        Optional<User> found = userRepo.findByEmail(user.getEmail());
        if (found.isPresent() && found.get().getPassword().equals(user.getPassword())) {
            response.put("status", "SUCCESS");
            response.put("userId", found.get().getId());
            response.put("email", found.get().getEmail());
        } else {
            response.put("status", "FAIL");
        }
        return response;
    }

    @PostMapping("/orders")
    public String placeOrder(@RequestBody Order order) {
        try {
            Order savedOrder = orderRepo.save(order);

            OrderItem item = new OrderItem(
                savedOrder.getId(), 
                savedOrder.getProductName(), 
                savedOrder.getPrice(), 
                1
            );
            orderItemRepo.save(item);

            return "Order placed successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error placing order: " + e.getMessage();
        }
    }

    @GetMapping("/orders/{userId}")
    public List<Order> getOrders(@PathVariable Long userId) {
        return orderRepo.findByUserId(userId);
    }
}