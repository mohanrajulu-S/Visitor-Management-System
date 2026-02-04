package com.example.visitormanagementsystem.Service;

import com.example.visitormanagementsystem.Entity.User;
import com.example.visitormanagementsystem.Exception.BadRequestException;
import com.example.visitormanagementsystem.Repository.UserRepository;
import com.example.visitormanagementsystem.Security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String login(String email, String password)
    {
        User user=userRepository.findByEmail(email)  .orElseThrow(() -> new BadRequestException("Invalid email"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }


//        if(!user.getPassword().equals(password))
//        {
//            throw new BadRequestException("Invalid password");
//        }

        return jwtUtil.generateToken(user.getEmail(),user.getRole().name(),user.getId());


    }
}
