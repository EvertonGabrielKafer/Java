package br.unipar.projeto.service;

import br.unipar.projeto.model.Espada;
import br.unipar.projeto.model.Garruncho;
import br.unipar.projeto.repository.EspadaRepository;
import org.springframework.stereotype.Service;

@Service
public class EspadaService {

    public String cadastrar(){return"Garruncho cadastrado com sucesso!";}

    public String listar(){return"Listando . . .";}

    public String editar(){return"Garruncho atualizado com sucesso!";}

    public String filtrar(){return"Filtrando . . .";}

    public String excluir(){return"Garruncho excluido com sucesso!";}



    public void validarQuantidade(Espada espada, Garruncho garruncho) {
        if (garruncho == null || garruncho.getPernas() == null) {
            throw new IllegalArgumentException(
                    "O garruncho precisa ter uma quantidade de pernas cadastrada."
            );
        }

        if (espada.getQuantidade() == null
                || espada.getQuantidade() > garruncho.getPernas()) {
            throw new IllegalArgumentException(
                    "A quantidade de espadas não pode ser maior que a quantidade de pernas do garruncho."
            );
        }
    }
}
