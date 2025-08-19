package com.devsu.client.service;

import com.devsu.client.dto.ClientDTO;
import com.devsu.client.entity.Client;
import com.devsu.client.exception.ClientNotFoundException;
import com.devsu.client.producer.ClientEventProducer;
import com.devsu.client.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository repository;
    private final ClientEventProducer eventProducer;
    private final String ACCOUNT_TYPE="Ahorros";

    public ClientDTO getById(Long id) {
        return toDto(getSingleClient(id));
    }

    public List<ClientDTO> getAll() {
        return repository.findAll()
                .stream()
                .map((client)->toDto(client))
                .toList();
    }


    public ClientDTO create(ClientDTO dto) {
        Client client = Client.builder()
                .name(dto.getName())
                .status(dto.getStatus())
                .gender(dto.getGender())
                .age(dto.getAge())
                .identification(dto.getIdentification())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .build();
        client = repository.save(client);
        ClientDTO newClient = toDto(client);
        //send to account-service
        eventProducer.publishClientCreated(newClient,ACCOUNT_TYPE);
        return newClient;
    }

    public ClientDTO update(Long id, ClientDTO dto) {
        Client clientExist = getSingleClient(id);
        clientExist.setPassword(valueOrDefault(dto.getPassword(), clientExist.getPassword()));
        clientExist.setStatus(valueOrDefault(dto.getStatus(),clientExist.getStatus()));
        clientExist.setAge(valueOrDefault(dto.getAge(),clientExist.getAge()));
        clientExist.setGender(valueOrDefault(dto.getGender(),clientExist.getGender()));
        clientExist.setAddress(valueOrDefault(dto.getAddress(),clientExist.getAddress()));
        clientExist.setIdentification(valueOrDefault(dto.getIdentification(),clientExist.getIdentification()));
        clientExist.setPhone(valueOrDefault(dto.getPhone(),clientExist.getPhone()));
        return toDto(repository.save(clientExist));
    }

    public void delete(Long id) {
        Client client = getSingleClient(id);
        repository.delete(client);
    }

    private Client getSingleClient(Long id) {
        return repository.findById(id)
                .orElseThrow(()->new ClientNotFoundException("Client with ID " + id + " not found"));
    }
    private ClientDTO toDto(Client client) {
        return ClientDTO.builder()
                .id(client.getId())
                .name(client.getName())
                .address(client.getAddress())
                .gender(client.getGender())
                .phone(client.getPhone())
                .status(client.getStatus())
                .identification(client.getIdentification())
                .age(client.getAge())
                .build();
    }
    private <T> T valueOrDefault(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }
}
