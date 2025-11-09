package com.bane.baneBackend.repository;

import com.bane.baneBackend.exception.ClientAlreadyMigratedException;
import com.bane.baneBackend.exception.ClientNotFoundException;
import com.bane.baneBackend.model.Client;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class ClientRepository {

    private final List<Client> legacyClients = new CopyOnWriteArrayList<>();
    private final List<Client> newClients = new CopyOnWriteArrayList<>();

    @PostConstruct
    public void initData() {
        legacyClients.add(new Client(1L, "Alice Johnson", "alice@example.com", false));
        legacyClients.add(new Client(2L, "Bob Smith", "bob@example.com", false));
        legacyClients.add(new Client(3L, "Carol White", "carol@example.com", false));
        legacyClients.add(new Client(4L, "David Brown", "david@example.com", false));
        legacyClients.add(new Client(5L, "Eve Davis", "eve@example.com", false));
        legacyClients.add(new Client(6L, "Frank Miller", "frank@example.com", false));
        legacyClients.add(new Client(7L, "Grace Wilson", "grace@example.com", false));
        legacyClients.add(new Client(8L, "Henry Clark", "henry@example.com", false));
        legacyClients.add(new Client(9L, "Ivy Lewis", "ivy@example.com", false));
        legacyClients.add(new Client(10L, "Jack Hall", "jack@example.com", false));
        legacyClients.add(new Client(11L, "Karen Allen", "karen@example.com", false));
        legacyClients.add(new Client(12L, "Leo Young", "leo@example.com", false));
    }

    public List<Client> findLegacyClients() {
        return legacyClients.stream()
                .filter(c -> !c.isMigrated())
                .toList();
    }

    public List<Client> findNewClients() {
        return new ArrayList<>(newClients);
    }

    public Client findById(Long id) {
        return legacyClients.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ClientNotFoundException(id));
    }

    public void migrateClient(Client client) {
        if (client.isMigrated()) {
            throw new ClientAlreadyMigratedException(client.getId());
        }
        client.setMigrated(true);
        newClients.add(new Client(client.getId(), client.getName(), client.getEmail(), true));
    }
}
