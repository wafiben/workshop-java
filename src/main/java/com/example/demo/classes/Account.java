package com.example.demo.classes;

public class Account {
    private String id;
    private String user;
    private String amount;

    public Account(String id, String user, String amount) {
        this.id = id;
        this.user = user;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
