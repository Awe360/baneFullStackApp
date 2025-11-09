package com.bane.baneBackend.service;
import com.bane.baneBackend.dto.requestDTO.ClientDTO;
import com.bane.baneBackend.mapper.ClientMapper;
import com.bane.baneBackend.model.Client;
import com.bane.baneBackend.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    public List<ClientDTO> getLegacyClients() {
        return repository.findLegacyClients().stream()
                .map(mapper::toDTO)
                .toList();
    }

    public List<ClientDTO> getNewClients() {
        return repository.findNewClients().stream()
                .map(mapper::toDTO)
                .toList();
    }

    public void migrateClient(Long id) {
        Client client = repository.findById(id);
        repository.migrateClient(client);
        log.info("Migrated client {} successfully", id);
    }
}