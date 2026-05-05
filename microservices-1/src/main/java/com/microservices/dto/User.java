package com.microservices.dto;

public record User(long id,String name,String username,String email,String password,String role) {
}
