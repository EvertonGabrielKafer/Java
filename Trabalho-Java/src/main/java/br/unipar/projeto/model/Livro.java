package br.unipar.projeto.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter


@Entity
@Table(name = "livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String nome;
    public String autor;
    public Double valor;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "livro") // um livo pode ter varios garrunchos
    private List<Garruncho> garruncho =  new ArrayList<>();
}
