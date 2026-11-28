package br.unipar.projeto.service;

import org.springframework.stereotype.Service;

@Service
public class GarrunchoService {

    public String cadastrar(){return"Garruncho cadastrado com sucesso!";}

    public String listar(){return"Listando . . .";}

    public String editar(){return"Garruncho atualizado com sucesso!";}

    public String filtrar(){return"Filtrando . . .";}

    public String excluir(){return"Garruncho excluido com sucesso!";}

}
