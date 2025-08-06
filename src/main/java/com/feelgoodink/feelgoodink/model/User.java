package com.feelgoodink.feelgoodink.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

@Document
public class User {

    @Id
    private String id;
    private String email;
    private String password;

    @DocumentReference
    private List<Booking> booking;

    public User() {
        // Default constructor
    }

    public User(String id, String email, String password, List<Booking> booking) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.booking = booking;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Booking> getBooking() {
        return booking;
    }

    public void setBooking(List<Booking> booking) {
        this.booking = booking;
    }

}