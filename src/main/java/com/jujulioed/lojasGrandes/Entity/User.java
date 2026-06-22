package com.jujulioed.lojasGrandes.entity;

import com.jujulioed.lojasGrandes.dto.UserDTO;

public class User {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private boolean userActive;
    private String createdAt;

    public User() {
    }

    public User(UserDTO userDTO) {
        this.name = userDTO.name();
        this.email = userDTO.email();
        this.phone = userDTO.telephone();
        this.address = userDTO.address();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public boolean isUserActive() {
        return userActive;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    // Setters
    // Note: `id` and `generatedAt` can't be changed after created.
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(String telephone) {
        this.phone = telephone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setUserActive(boolean userActive) {
        this.userActive = userActive;
    }

    
}
