package com.soa.user.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.soa.user.dto.UserDataDto;
import com.soa.user.entity.ApplicationUser;
import com.soa.user.repo.ApplicationUserRepository;
import com.soa.util.FormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserCrudService {
    @Autowired
    protected ApplicationUserRepository userRepository;

    @Autowired
    protected PasswordEncoder passwordEncoder;

    public ApplicationUser updateUser(UserDataDto input) throws JsonProcessingException {
        Optional<ApplicationUser> existingUser = userRepository.findByEmail(input.getEmail());
        ApplicationUser user;
        if (existingUser.isPresent()) {
            user = existingUser.get();
            if (!FormatUtils.isNullOrEmpty(input.getEmail())) {
                user.setEmail(input.getEmail());
            }
            if (!FormatUtils.isNullOrEmpty(input.getFullName())) {
                user.setFullName(input.getFullName());
            }
            if (!FormatUtils.isNullOrEmpty(input.getPassword())) {
                user.setPassword(passwordEncoder.encode(input.getPassword()));
            }
        } else {
            user = ApplicationUser.builder()
                    .fullName(input.getFullName())
                    .email(input.getEmail())
                    .password(passwordEncoder.encode(input.getPassword()))
                    .build();
        }

        return userRepository.save(user);
    }
}
