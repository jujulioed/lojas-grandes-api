package com.jujulioed.lojasGrandes.Entity;

public class User {
    private int id;
    private String name;
    private String email;
    private String telephone;
    private String address;
    private boolean userActive;
    private String createdAt;

    public User(int id, String name, String email, String telephone, String address, boolean userActive, String createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.telephone = telephone;
        this.address = address;
        this.userActive = userActive;
        this.createdAt = createdAt;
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
        return telephone;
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
        this.telephone = telephone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setUserActive(boolean userActive) {
        this.userActive = userActive;
    }

    
}
