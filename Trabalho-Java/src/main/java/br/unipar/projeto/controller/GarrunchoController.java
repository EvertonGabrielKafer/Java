package br.unipar.projeto.controller;

import br.unipar.projeto.model.Garruncho;
import br.unipar.projeto.model.Livro;
import br.unipar.projeto.repository.GarrunchoRepository;
import br.unipar.projeto.repository.LivroRepository;
import br.unipar.projeto.service.GarrunchoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/biblioteca")
public class GarrunchoController {

    private final LivroRepository livroRepository;
    private final GarrunchoRepository garrunchoRepository;
    private final GarrunchoService garrunchoService;

    public GarrunchoController(LivroRepository livroRepository, GarrunchoRepository garrunchoRepository, GarrunchoService garrunchoService) {
        this.livroRepository = livroRepository;
        this.garrunchoRepository = garrunchoRepository;
        this.garrunchoService = garrunchoService;
    }

    @GetMapping("/listar-garruncho")
    public List<Garruncho> listarGarruncho() {
        return garrunchoRepository.findAll();
    }

    @PostMapping("/{id}/garrunchos")
    public ResponseEntity<String> gravarGarruncho(@PathVariable Long id, @RequestBody(required = false) Garruncho garruncho) {

        if (garruncho == null || garruncho.getNome() == null || garruncho.getNome().isBlank()
                || garruncho.getPernas() == null || garruncho.getPernas() <= 0) {
            return ResponseEntity.badRequest().body("Informe descrição e pernas positivo.");
        }

        Livro livro = livroRepository.findById(id).orElse(null);
        if (livro == null) {
            return ResponseEntity.notFound().build();
        }

        garruncho.setLivro(livro);
        Garruncho salva = garrunchoRepository.save(garruncho);
        return ResponseEntity.ok("Garruncho " + salva.getId() + " gravada para o livro " + id + ".");
    }

    @PutMapping("editar-garruncho/{id}")
    public ResponseEntity<String> editar(@PathVariable Integer id, @RequestBody Garruncho garruncho) {
        garruncho.setId(id);
        garrunchoRepository.save(garruncho);
        return ResponseEntity.ok(garrunchoService.editar());
    }

    @DeleteMapping("/deletar-garruncho/{id}")
    public ResponseEntity<String> excluir(@PathVariable Integer id) {
        garrunchoRepository.deleteById(id);
        return ResponseEntity.ok(garrunchoService.excluir());
    }

    @GetMapping("/filtrar-garruncho")
    public ResponseEntity<List<Garruncho>> filtrarGarruncho(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer pernas,
            @RequestParam(required = false) Long id) {
        List<Garruncho> resultado =
                garrunchoRepository.filtrarGarruncho(nome, pernas, id);
        return ResponseEntity.ok(resultado);
    }
}
