package com.devsu.client.service;

import com.devsu.client.dto.ClientDTO;
import com.devsu.client.entity.Client;
import com.devsu.client.producer.ClientEventProducer;
import com.devsu.client.repository.ClientRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.ActiveProfiles;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ActiveProfiles("test")
@ExtendWith(MockitoExtension.class)
public class ClientServiceTest {
    @Mock
    private ClientRepository repository;

    @Mock
    private ClientEventProducer producer;

    private ClientService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new ClientService(repository,producer);

    }

    @Test
    void testClientCreate_ReturnsDTO () {
        //Arrange
        ClientDTO dto = ClientDTO.builder()
                .name("Jose Sandoval")
                .gender("Male")
                .age(47)
                .identification("123456789")
                .address("123 street")
                .phone("11-123456")
                .status(true)
                .password("secret")
                .build();

        Client clientExpected = Client.builder()
                .name(dto.getName())
                .gender(dto.getGender())
                .age(dto.getAge())
                .identification(dto.getIdentification())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .status(dto.getStatus())
                .build();
        when(repository.save(any(Client.class))).thenReturn(clientExpected);

        //Act
        ClientDTO clientResult = service.create(dto);

        //Assert
        Assertions.assertNotNull(clientResult);
        Assertions.assertEquals(clientExpected.getName(),clientResult.getName());
        Assertions.assertEquals(clientExpected.getGender(),clientResult.getGender());
        Assertions.assertEquals(clientExpected.getAge(),clientResult.getAge());
        Assertions.assertEquals(clientExpected.getAddress(),clientResult.getAddress());
        Assertions.assertEquals(clientExpected.getIdentification(),clientResult.getIdentification());
        Assertions.assertEquals(clientExpected.getStatus(),clientResult.getStatus());
        Assertions.assertTrue(clientResult.getStatus());
        verify(repository, times(1)).save(any(Client.class));
    }
}
