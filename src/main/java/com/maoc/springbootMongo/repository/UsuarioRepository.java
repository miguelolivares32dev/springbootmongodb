package com.maoc.springbootMongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.maoc.springbootMongo.model.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    
    // Métodos personalizados opcionales
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}