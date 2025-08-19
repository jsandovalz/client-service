package com.devsu.client.integration;

import com.devsu.client.exception.ClientNotFoundException;
import com.devsu.client.service.ClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
public class ClientIntegrationTest {
    @Autowired
    ClientService clientService;

    @Autowired
    MockMvc mockMvc;

    @Test
    void whenClientNotFound_thenReturns404() throws Exception{

        mockMvc.perform(get("/api/clients/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Client with ID 999 not found"));

        assertThrows(ClientNotFoundException.class, () -> clientService.getById(999L));

    }
}
