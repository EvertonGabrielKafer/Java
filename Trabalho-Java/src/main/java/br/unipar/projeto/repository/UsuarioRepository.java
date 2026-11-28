package br.unipar.projeto.repository;

import aj.org.objectweb.asm.commons.Remapper;
import br.unipar.projeto.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    @Query("""
        SELECT l FROM Usuario l
            WHERE (:nome IS NULL OR l.nome = :nome)
            AND (:usuario IS NULL OR l.usuario = :usuario)
            AND (:senha IS NULL OR l.senha = :senha)
    """)
    List<Usuario> filtrarUsuario(
            @Param("nome") String nome,
            @Param("usuario") String usuario,
            @Param("senha") String senha
    );

    Optional<Usuario> findByUsuario(String username);
}
