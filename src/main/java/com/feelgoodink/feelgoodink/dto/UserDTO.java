package com.feelgoodink.feelgoodink.dto;

import java.util.List;

import com.feelgoodink.feelgoodink.model.Booking;

public class UserDTO {
    private String id;
    private String email;
    private List<Booking> booking;
    private String token;

    public UserDTO() {

    }

    public UserDTO(String id, String email, List<Booking> booking, String token) {
        this.id = id;
        this.email = email;
        this.booking = booking;
        this.token = token;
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

    public List<Booking> getBooking() {
        return booking;
    }

    public void setBooking(List<Booking> booking) {
        this.booking = booking;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}
