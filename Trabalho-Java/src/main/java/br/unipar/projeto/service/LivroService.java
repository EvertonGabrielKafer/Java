package br.unipar.projeto.service;

import org.springframework.stereotype.Service;

@Service
public class LivroService {

    public String cadastrar(){return"Livro cadastrado com sucesso!";}

    public String listar(){return"Listando . . .";}

    public String editar(){return"Livro atualizado com sucesso!";}

    public String filtrar(){return"Filtrando . . .";}

    public String excluir(){return"Livro excluido com sucesso!";}
}
