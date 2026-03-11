package com.lmh.app.service;

import com.lmh.app.model.entity.Usuario;

import java.util.List;

public interface UsuarioService {

    Usuario guardarUsuario(Usuario usuario);
    Usuario buscarUsuario(Integer idUsuario);
    List<Usuario> listarUsuarios();
    void eliminarUsuario(Usuario usuario);

}
