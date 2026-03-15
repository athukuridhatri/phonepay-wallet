package com.phonepe.phonepay_wallet.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phoneNumber;
    private String upiId;
    private String pin;

    public User() {}

    public User(String name, String phoneNumber, String upiId, String pin) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.upiId = upiId;
        this.pin = pin;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getUpiId() { return upiId; }
    public String getPin() { return pin; }

    public void setName(String name) { this.name = name; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setUpiId(String upiId) { this.upiId = upiId; }
    public void setPin(String pin) { this.pin = pin; }
}