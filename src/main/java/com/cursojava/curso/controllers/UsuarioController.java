package com.cursojava.curso.controllers;

import com.cursojava.curso.dao.UsuarioDao;
import com.cursojava.curso.models.Usuario;
import com.cursojava.curso.util.JWTUtil;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
public class UsuarioController {

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private JWTUtil jWTUtil;

    @RequestMapping(value = "api/usuarios/{id}", method = RequestMethod.GET)
    public  Usuario getUsuario(@PathVariable Long id) {
        Usuario usuario = new Usuario();
        usuario.setNombre("Tony");
        usuario.setApellido("Huaman");
        usuario.setEmail("prueba@prueba.com");
        usuario.setTelefono("9999222299");
        return usuario;
    }

    @RequestMapping(value = "api/usuarios")
    public List<Usuario> listUsuarios(@RequestHeader(value = "Authorization") String token) {

        if (!validarToken(token)) return null;

        return usuarioDao.getUsuarios();
    }

    private boolean validarToken(String token) {
        String userId = jWTUtil.getKey(token);
        log.info(userId);
        return userId != null;
    }

    @RequestMapping(value = "api/usuarios/{id}", method = RequestMethod.DELETE)
    public void eliminarUsuarios(@RequestHeader(value = "Authorization") String token, @PathVariable Long id) {
        if (!validarToken(token)) return;
        usuarioDao.eliminar(id);
    }

    @RequestMapping(value = "api/usuarios", method = RequestMethod.POST)
    public void registrarUsuarios(@RequestBody Usuario usuario) {
        log.info("Registrando usuario {}", usuario);

        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        String hash = argon2.hash(1, 1024, 1, usuario.getPassword());
        usuario.setPassword(hash);

        usuarioDao.registrarUsuario(usuario);
    }

}
