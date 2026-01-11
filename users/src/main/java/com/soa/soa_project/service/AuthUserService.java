package com.soa.soa_project.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.soa.soa_project.kafka.producer.KafkaProducer;
import com.soa.user.dto.UserDataDto;
import com.soa.user.entity.ApplicationUser;
import com.soa.user.service.UserCrudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class AuthUserService {
    @Autowired
    protected KafkaProducer producer;

    @Autowired
    protected UserCrudService userCrudService;

    @Autowired
    protected ObjectMapper mapper;

    public UserDataDto updateUser(UserDataDto input) throws JsonProcessingException {
        ApplicationUser result = userCrudService.updateUser(input);
        sendToHost(input);
        return UserDataDto.builder()
                .email(result.getEmail())
                .fullName(result.getFullName())
                .build();
    }

    public void sendToHost(UserDataDto input) {
        producer.sendMessage("user-topic", input);
    }
}

