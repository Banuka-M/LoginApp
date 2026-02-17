package com.example.Login.data;

import com.example.Login.model.Login;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface LoginRepository extends MongoRepository<Login, String> {
    Optional<Login> findByEmail(String email);
}
