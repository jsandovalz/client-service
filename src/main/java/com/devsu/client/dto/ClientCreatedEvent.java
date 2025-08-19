package com.devsu.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClientCreatedEvent {
    private Long clientId;
    private String name;
    private String accountNumber;
    private String accountType;
    private BigDecimal initialBalance;
}
