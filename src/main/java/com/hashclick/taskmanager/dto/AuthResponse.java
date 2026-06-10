package com.hashclick.taskmanager.dto;
public class AuthResponse {
    private String token, name, email;
    public AuthResponse(String token, String name, String email) { this.token=token; this.name=name; this.email=email; }
    public String getToken() { return token; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
