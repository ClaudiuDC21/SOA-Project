package com.soa.soa_project.kafka.producer;

import com.soa.user.dto.UserDataDto;
import com.soa.user.entity.ApplicationUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    @Autowired
    protected KafkaTemplate<String, UserDataDto> kafkaTemplate;

    public void sendMessage(String topic, UserDataDto message) {
        kafkaTemplate.send(topic, message);
    }
}
