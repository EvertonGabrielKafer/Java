package br.unipar.projeto.controller;


import br.unipar.projeto.model.Livro;
import br.unipar.projeto.repository.LivroRepository;
import br.unipar.projeto.service.LivroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/biblioteca")
public class LivroController {
    private final LivroRepository livroRepository;
    private final LivroService livroService;

    public LivroController(LivroRepository livroRepository, LivroService livroService) {
        this.livroRepository = livroRepository;
        this.livroService = livroService;
    }

    @GetMapping("/listar-livro")
    public List<Livro> listarlivro() {
        return livroRepository.findAll();
    }

    @PostMapping("/criar-livro")
    public ResponseEntity<String> cadastrar(@RequestBody Livro livro) {
        livroRepository.save(livro);
        return ResponseEntity.ok(livroService.cadastrar());
    }

    @PutMapping("editar-livro/{id}")
    public ResponseEntity<String> editar(@PathVariable Long id, @RequestBody Livro livro) {
        livro.setId(id);
        livroRepository.save(livro);
        return ResponseEntity.ok(livroService.editar());
    }

    @DeleteMapping("/deletar-livro/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        livroRepository.deleteById(id);
        return ResponseEntity.ok(livroService.excluir());
    }

    @GetMapping("/filtrar-livro")
    public ResponseEntity<List<Livro>> filtrarLivros(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) Double valor) {
        List<Livro> resultado =
                livroRepository.filtrarLivros(nome, autor, valor);
        return ResponseEntity.ok(resultado);
    }
}
