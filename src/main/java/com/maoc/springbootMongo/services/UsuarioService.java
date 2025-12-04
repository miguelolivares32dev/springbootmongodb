package com.maoc.springbootMongo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maoc.springbootMongo.model.Usuario;
import com.maoc.springbootMongo.repository.UsuarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    // CREATE
    public Usuario crearUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
    
    // READ - Todos
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }
    
    // READ - Por ID
    public Optional<Usuario> obtenerPorId(String id) {
        return usuarioRepository.findById(id);
    }
    
    // UPDATE
    public Usuario actualizarUsuario(String id, Usuario usuarioActualizado) {
        return usuarioRepository.findById(id)
            .map(usuario -> {
                usuario.setNombre(usuarioActualizado.getNombre());
                usuario.setEmail(usuarioActualizado.getEmail());
                usuario.setEdad(usuarioActualizado.getEdad());
                return usuarioRepository.save(usuario);
            })
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }
    
    // DELETE
    public void eliminarUsuario(String id) {
        usuarioRepository.deleteById(id);
    }
    
    // Verificar si existe
    public boolean existeUsuario(String id) {
        return usuarioRepository.existsById(id);
    }
}