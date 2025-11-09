package com.bane.baneBackend.mapper;

import com.bane.baneBackend.dto.requestDTO.ClientDTO;
import com.bane.baneBackend.model.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public ClientDTO toDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setEmail(client.getEmail());
        return dto;
    }
}