package com.mouni.riskguardrail.controller;

import com.mouni.riskguardrail.model.Order;
import com.mouni.riskguardrail.repository.OrderRepository;
import com.mouni.riskguardrail.service.RiskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CheckoutController {

    @Autowired
    private RiskService riskService;

    @Autowired
    private OrderRepository repo;

    @PostMapping("/checkout")
    public Order checkout(@RequestBody Map<String, Object> data) {
        Map<String, Object> risk = riskService.callPython(data);

        Order o = new Order();
        o.setProduct((String) data.get("product"));
        o.setCustomerName((String) data.get("customerName"));
        o.setEmail((String) data.get("email"));
        o.setCity((String) data.get("city"));
        o.setPaymentMethod((String) data.get("paymentMethod"));
        o.setCouponCode((String) data.get("couponCode"));
        o.setAmount(Integer.parseInt(data.get("amount").toString()));
        Object newUser = data.get("isNewUser");
        o.setIsNewUser(newUser != null && Boolean.parseBoolean(newUser.toString()));

        o.setRiskScore((Integer) risk.get("riskScore"));
        o.setDecision((String) risk.get("decision"));
        o.setReason((String) risk.get("reason"));
        o.setAiExplanation((String) risk.get("aiExplanation"));

        return repo.save(o);
    }

    @PostMapping("/risk/evaluate")
    public Map<String, Object> evaluate(@RequestBody Map<String, Object> data) {
        return riskService.callPython(data);
    }

    @GetMapping("/risk/all")
    public List<Order> getAll() {
        return repo.findAll();
    }
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}