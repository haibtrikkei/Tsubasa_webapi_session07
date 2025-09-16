package edu.model.dto.request;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserRegister {
    private String username;
    private String password;
    private String fullName;
    private String address;
    private String email;
    private String phone;
    private List<String> roles;  // "roles":["ROLE_ADMIN","ROLE_USER", "ROLE_MODERATOR"]
}
