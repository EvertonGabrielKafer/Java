package br.unipar.projeto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Espada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    public String nome;
    public String cor;
    public Integer quantidade;

    @JsonIgnore
    @ManyToOne
    public Garruncho garruncho;
}