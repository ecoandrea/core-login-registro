package com.cristina.demo.Repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cristina.demo.Models.Usuario;

@Repository
public interface UsuarioRepositorio extends CrudRepository<Usuario, Long> {
Optional<Usuario> findByNombreUsuario(String  nombreUsuario);



}
