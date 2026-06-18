package com.isaguler.sb4_grpc_server.repository;

import org.springframework.stereotype.Component;

@Component
public class StorageRepository {

    public record Storage(Long id, Long bookId, Long count) {
    }

    public Storage findByBookId(Long bookId) {
        return new Storage(1L, bookId, 97L);
    }
}
