package com.lmh.app.controller;

import com.lmh.app.model.entity.Usuario;
import com.lmh.app.service.UsuarioService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.primefaces.PrimeFaces;
import org.springframework.stereotype.Component;


@Getter
@Setter
@Component
@ViewScoped
public class UsuarioController implements Serializable {

    private UsuarioService usuarioService;

    public UsuarioController() {
    }

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    private Usuario usuario;
    private List<Usuario> usuariosList = new ArrayList<>();

    public void nuevo() {
        usuario = new Usuario();
    }

    public void guardar(){
        if(usuario.getIdUsuario() == null) {
            usuarioService.guardarUsuario(usuario);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Usuario Agregado"));
        } else {
            usuarioService.guardarUsuario(usuario);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Usuario Actualizado"));
        }
        nuevo();
        PrimeFaces.current().executeScript("PF('dlgUsuario').hide()");
        PrimeFaces.current().ajax().update("form:messages", "form:tblUsuarios");
    }

    public List<Usuario> obtenerUsuarios() {
        usuariosList = usuarioService.listarUsuarios();
        return usuariosList;
    }

    public void buscarUsuario(Usuario usuario) {
        this.usuario = usuarioService.buscarUsuario(usuario.getIdUsuario());
    }

    public void eliminar() {
        usuariosList.remove(usuario);
        usuarioService.eliminarUsuario(usuario);
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Usuario Eliminado"));
        PrimeFaces.current().ajax().update("form:messages", "form:tblUsuarios");
    }
}
