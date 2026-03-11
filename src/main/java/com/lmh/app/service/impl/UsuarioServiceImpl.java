package com.lmh.app.service.impl;

import com.lmh.app.model.entity.Usuario;
import com.lmh.app.repository.UsuarioRepository;
import com.lmh.app.service.UsuarioService;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private UsuarioRepository userRepository;

    public UsuarioServiceImpl(UsuarioRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Usuario guardarUsuario(Usuario usuario) {
        System.out.println("Usuario a insertar:" + usuario.getUsuario() + " - " + usuario.getPassword());
        return userRepository.save(usuario);
    }

    @Override
    public Usuario buscarUsuario(Integer idUsuario) {
        System.out.println("Usuario a buscar:" + idUsuario);
        return userRepository.findById(idUsuario).orElse(null);
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return (List<Usuario>) userRepository.findAll();
    }

    @Override
    public void eliminarUsuario(Usuario usuario) {
        System.out.println("Usuario a eliminar:" + usuario.getIdUsuario()
        );
        userRepository.delete(usuario);
    }

}
