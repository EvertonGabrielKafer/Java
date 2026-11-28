package br.unipar.projeto.repository;

import br.unipar.projeto.model.Garruncho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GarrunchoRepository extends JpaRepository<Garruncho, Integer> {

    @Query("""
        SELECT l FROM Garruncho l
            WHERE (:nome IS NULL OR l.nome = :nome)
            AND (:pernas IS NULL OR l.pernas = :pernas)
            AND (:id IS NULL OR l.livro.id = :id)
    """)
    List<Garruncho> filtrarGarruncho(
            @Param("nome") String nome,
            @Param("pernas") Integer pernas,
            @Param("id") Long id
    );

}