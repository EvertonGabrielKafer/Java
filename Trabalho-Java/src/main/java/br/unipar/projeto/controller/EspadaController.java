package br.unipar.projeto.controller;

import br.unipar.projeto.model.Espada;
import br.unipar.projeto.model.Garruncho;
import br.unipar.projeto.repository.EspadaRepository;
import br.unipar.projeto.repository.GarrunchoRepository;
import br.unipar.projeto.service.EspadaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/biblioteca")
public class EspadaController {

    private final EspadaRepository espadaRepository;
    private final EspadaService espadaService;
    private final GarrunchoRepository garrunchoRepository;

    public EspadaController(EspadaRepository espadaRepository, GarrunchoRepository garrunchoRepository, EspadaService espadaService) {
        this.espadaRepository = espadaRepository;
        this.espadaService = espadaService;
        this.garrunchoRepository = garrunchoRepository;
    }

    @GetMapping("/listar-espada")
    public List<Espada> listarEspada(){
        return espadaRepository.findAll();
    }

    @PostMapping("/{id}/espadas")
    public ResponseEntity<?> gravarEspada(
            @PathVariable Integer id,
            @RequestBody(required = false) Espada espada
    ) {
        if (espada == null
                || espada.getNome() == null || espada.getNome().isBlank()
                || espada.getCor() == null || espada.getCor().isBlank()
                || espada.getQuantidade() == null || espada.getQuantidade() <= 0) {
            return ResponseEntity.badRequest()
                    .body("Informe nome, cor e uma quantidade positiva.");
        }

        Garruncho garruncho = garrunchoRepository.findById(id).orElse(null);
        if (garruncho == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            espadaService.validarQuantidade(espada, garruncho);
        } catch (IllegalArgumentException erro) {
            return ResponseEntity.badRequest().body(erro.getMessage());
        }

        espada.setGarruncho(garruncho);
        Espada salva = espadaRepository.save(espada);

        return ResponseEntity.ok(salva);
    }

    @PutMapping("/editar-espada/{id}")
    public ResponseEntity<?> editar(
            @PathVariable Integer id,
            @RequestBody Espada dados
    ) {
        Espada espada = espadaRepository.findById(id).orElse(null);
        if (espada == null) {
            return ResponseEntity.notFound().build();
        }

        if (dados.getNome() == null || dados.getNome().isBlank()
                || dados.getCor() == null || dados.getCor().isBlank()
                || dados.getQuantidade() == null || dados.getQuantidade() <= 0) {
            return ResponseEntity.badRequest()
                    .body("Informe nome, cor e uma quantidade positiva.");
        }

        try {
            espadaService.validarQuantidade(dados, espada.getGarruncho());
        } catch (IllegalArgumentException erro) {
            return ResponseEntity.badRequest().body(erro.getMessage());
        }

        espada.setNome(dados.getNome());
        espada.setCor(dados.getCor());
        espada.setQuantidade(dados.getQuantidade());

        return ResponseEntity.ok(espadaRepository.save(espada));
    }

    @DeleteMapping("/deletar-espada/{id}")
    public ResponseEntity<String> excluir(@PathVariable Integer id) {
        espadaRepository.deleteById(id);
        return ResponseEntity.ok(espadaService.excluir());
    }

    @GetMapping("/filtrar-espada")
    public ResponseEntity<List<Espada>> filtrarEspada(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String cor,
            @RequestParam(required = false) Integer quantidade,
            @RequestParam(required = false) Integer id) {
        List<Espada> resultado =
                espadaRepository.filtrarEspada(nome, cor, quantidade, id);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/livros/{livroId}/espadas")
    public List<Espada> listarPorLivro(@PathVariable Long livroId) {
        return espadaRepository.listarPorLivroId(livroId);
    }
}
