package br.unipar.projeto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Garruncho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    public String nome;
    public Integer pernas;

    @JsonIgnore
    @ManyToOne
    public Livro livro;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "garruncho")
    private List<Espada> espada =  new ArrayList<>();
}

