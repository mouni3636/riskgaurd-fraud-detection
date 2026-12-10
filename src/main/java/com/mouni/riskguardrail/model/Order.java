package com.mouni.riskguardrail.model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String product;
    private String customerName;
    private String email;
    private String city;
    private String paymentMethod;
    private String couponCode;
    private int amount;
    private int riskScore;
    private String decision;
    private String reason;
    private String aiExplanation;
    private boolean isNewUser;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProduct() { return product; }
    public void setProduct(String p) { this.product = p; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String s) { this.customerName = s; }
    public String getEmail() { return email; }
    public void setEmail(String s) { this.email = s; }
    public String getCity() { return city; }
    public void setCity(String s) { this.city = s; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String s) { this.paymentMethod = s; }
    public String getCouponCode() { return couponCode; }
    public void setCouponCode(String s) { this.couponCode = s; }
    public int getAmount() { return amount; }
    public void setAmount(int a) { this.amount = a; }
    public int getRiskScore() { return riskScore; }
    public void setRiskScore(int s) { this.riskScore = s; }
    public String getDecision() { return decision; }
    public void setDecision(String s) { this.decision = s; }
    public String getReason() { return reason; }
    public void setReason(String s) { this.reason = s; }
    public String getAiExplanation() { return aiExplanation; }
    public void setAiExplanation(String s) { this.aiExplanation = s; }
    public boolean getIsNewUser() { return isNewUser; }
    public void setIsNewUser(boolean b) { this.isNewUser = b; }
}