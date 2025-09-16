package edu.service.impl;

import edu.model.dto.request.UserRegister;
import edu.model.entity.Role;
import edu.model.entity.Users;
import edu.repo.RoleRepository;
import edu.repo.UserRepository;
import edu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Users registerUser(UserRegister userRegister) {
        //Chuyển đổi dl UserRegister về dữ liệu Users
        Users user = Users.builder()
                .username(userRegister.getUsername())
                .password(passwordEncoder.encode(userRegister.getPassword()))
                .fullName(userRegister.getFullName())
                .email(userRegister.getEmail())
                .phone(userRegister.getPhone())
                .address(userRegister.getAddress())
                .roles(mapToListRole(userRegister.getRoles()))
                .status(true)
                .build();
        return userRepository.save(user);
    }

    private List<Role> mapToListRole(List<String> roles) {
        List<Role> roleList = new ArrayList<>();
        if(roles!=null && roles.size()>0){
            roles.forEach(role -> {
                roleList.add(roleRepository.findByRoleName(role).orElseThrow(()-> new NoSuchElementException("Không tồn tại role :"+role)));
            });
        }else{
            roleList.add(roleRepository.findByRoleName("ROLE_USER").orElseThrow(()-> new NoSuchElementException("Không tồn tại role ROLE_USER")));
        }
        return roleList;
    }
}
