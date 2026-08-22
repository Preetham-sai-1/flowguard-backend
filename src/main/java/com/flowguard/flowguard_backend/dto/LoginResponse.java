package com.flowguard.flowguard_backend.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LoginResponse {
    private long id;
    private String name;
    private String email;
    private String message;
}
