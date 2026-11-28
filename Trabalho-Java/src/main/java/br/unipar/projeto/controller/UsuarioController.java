package br.unipar.projeto.controller;

import java.util.List;

import br.unipar.projeto.model.Usuario;
import br.unipar.projeto.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class UsuarioController {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @PostMapping("/criar-usuario")
    public Usuario cadastrar(@RequestBody Usuario usuario){
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuarioRepository.save(usuario);

    }

    @GetMapping("/listar-usuario")
    public List<Usuario> listarusuario(){
        return usuarioRepository.findAll();
    }

    @PutMapping("editar-usuario/{id}")
    public Usuario editar(@PathVariable Long id, @RequestBody Usuario usuario){
        usuario.setId(id);
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuarioRepository.save(usuario);
    }

    @DeleteMapping("/deletar-usuario/{id}")
    public void excluir(@PathVariable Long id){

        usuarioRepository.deleteById(Math.toIntExact(id));
    }
}