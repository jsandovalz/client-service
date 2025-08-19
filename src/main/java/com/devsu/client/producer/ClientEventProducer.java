package com.devsu.client.producer;

import com.devsu.client.config.RabbitConfig;
import com.devsu.client.dto.ClientCreatedEvent;
import com.devsu.client.dto.ClientDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class ClientEventProducer {
    private final RabbitTemplate rabbitTemplate;

    public void publishClientCreated(ClientDTO client, String typeTransaction) {
        ClientCreatedEvent event = ClientCreatedEvent.builder()
                .clientId(client.getId())
                .name(client.getName())
                .accountNumber(client.getIdentification())
                .accountType(typeTransaction)
                .initialBalance(BigDecimal.valueOf(1000))
                .build();

        rabbitTemplate.convertAndSend(
                RabbitConfig.CLIENT_EXCHANGE,
                RabbitConfig.CLIENT_CREATED_ROUTING_KEY,
                event
        );
    }

}
