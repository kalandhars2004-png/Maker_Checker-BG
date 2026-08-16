package com.makerchecker.dto;

import com.makerchecker.enumeration.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterRequest {
    private String email;
    private String password;
    private String name;
    private Role role;
    private Double balance;
}
