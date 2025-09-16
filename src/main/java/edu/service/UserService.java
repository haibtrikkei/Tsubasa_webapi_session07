package edu.service;

import edu.model.dto.request.UserRegister;
import edu.model.entity.Users;

public interface UserService {
    Users registerUser(UserRegister  userRegister);
}
