package com.bane.baneBackend.controller;

import com.bane.baneBackend.dto.requestDTO.ClientDTO;
import com.bane.baneBackend.dto.responseDTO.MigrationResponseDTO;
import com.bane.baneBackend.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")  // Vue dev server
public class ClientController {

    private final ClientService service;

    @GetMapping("/legacy/clients")
    public ResponseEntity<List<ClientDTO>> getLegacyClients() {
        return ResponseEntity.ok(service.getLegacyClients());
    }

    @GetMapping("/new/clients")
    public ResponseEntity<List<ClientDTO>> getNewClients() {
        return ResponseEntity.ok(service.getNewClients());
    }

    @PostMapping("/migrate/{id}")
    public ResponseEntity<MigrationResponseDTO> migrateClient(@PathVariable Long id) {
        service.migrateClient(id);
        return ResponseEntity.ok(new MigrationResponseDTO(
                "Migrated client " + id + " successfully"
        ));
    }
}
