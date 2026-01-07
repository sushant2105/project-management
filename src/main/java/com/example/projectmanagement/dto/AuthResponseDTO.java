package com.example.projectmanagement.dto;

public class AuthResponseDTO {

    private String accessToken;
    private String userName;

    public AuthResponseDTO(String accessToken, String userName) {
        this.accessToken = accessToken;
        this.userName = userName;
    }

    public String getToken() {
        return accessToken;
    }

    public void setToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getUsername() {
        return userName;
    }

    public void setUsername(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "AuthResponseDTO{" +
                "username='" + userName + '\'' +
                '}';
    }
}

