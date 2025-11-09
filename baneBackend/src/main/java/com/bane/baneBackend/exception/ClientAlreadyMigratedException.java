package com.bane.baneBackend.exception;


public class ClientAlreadyMigratedException extends RuntimeException {
    public ClientAlreadyMigratedException(Long id) {
        super("Client with id " + id + " is already migrated");
    }
}