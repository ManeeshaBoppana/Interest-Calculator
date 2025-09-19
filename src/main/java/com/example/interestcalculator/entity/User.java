// User.java
package com.example.interestcalculator.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private LocalDate date;
    
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;
    
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal rateOfInterest;
    
    @Column(nullable = false)
    private String mobileNumber;
    
    @Column(nullable = false)
    private String village;
    
    // Constructors
    public User() {}
    
    public User(String name, LocalDate date, BigDecimal amount, BigDecimal rateOfInterest, String mobileNumber, String village) {
        this.name = name;
        this.date = date;
        this.amount = amount;
        this.rateOfInterest = rateOfInterest;
        this.mobileNumber = mobileNumber;
        this.village = village;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public BigDecimal getRateOfInterest() { return rateOfInterest; }
    public void setRateOfInterest(BigDecimal rateOfInterest) { this.rateOfInterest = rateOfInterest; }
    
    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    
    // Calculate interest
 // Calculate interest using rateOfInterest
    public BigDecimal calculateInterest() {
        LocalDate currentDate = LocalDate.now();
        long monthsBetween = java.time.temporal.ChronoUnit.MONTHS.between(date, currentDate);

        // (amount * rateOfInterest / 100) * months
        BigDecimal monthlyInterest = amount
                .multiply(rateOfInterest)
                .divide(new BigDecimal("100"), 2, BigDecimal.ROUND_HALF_UP);

        BigDecimal interest = monthlyInterest.multiply(new BigDecimal(monthsBetween));

        return interest.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    // Calculate total amount (principal + interest)
    public BigDecimal calculateTotalAmount() {
        return amount.add(calculateInterest());
    }

}