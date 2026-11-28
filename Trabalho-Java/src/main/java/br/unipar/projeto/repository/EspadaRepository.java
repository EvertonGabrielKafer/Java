package br.unipar.projeto.repository;

import br.unipar.projeto.model.Espada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EspadaRepository extends JpaRepository<Espada, Integer> {

    @Query("""
        SELECT e FROM Espada e
        WHERE (:nome IS NULL OR e.nome = :nome)
          AND (:cor IS NULL OR e.cor = :cor)
          AND (:quantidade IS NULL OR e.quantidade = :quantidade)
          AND (:idGarruncho IS NULL OR e.garruncho.id = :idGarruncho)
        """)
    List<Espada> filtrarEspada(
            @Param("nome") String nome,
            @Param("cor") String cor,
            @Param("quantidade") Integer quantidade,
            @Param("idGarruncho") Integer idGarruncho
    );


    @Query("""
    SELECT e FROM Espada e
    WHERE e.garruncho.livro.id = :livroId
    """)
    List<Espada> listarPorLivroId(@Param("livroId") Long livroId);
}
