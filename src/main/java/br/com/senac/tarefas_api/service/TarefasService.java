package br.com.senac.tarefas_api.service;


import br.com.senac.tarefas_api.dtos.TarefasFiltroDto;
import br.com.senac.tarefas_api.dtos.TarefasRequestDto;
import br.com.senac.tarefas_api.entidades.Tarefas;
import br.com.senac.tarefas_api.repositorios.TarefasRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefasService {

    private TarefasRepositorio tarefasRepositorio;

    public TarefasService(TarefasRepositorio tarefasRepositorio) {
        this.tarefasRepositorio = tarefasRepositorio;
    }

    public List<Tarefas> listar (TarefasFiltroDto filtro ){
        if(filtro.getNome() != null) {
            return tarefasRepositorio.findByNomeContaining(filtro.getNome());
        }

        if(filtro.getDataInicio() != null) {
            return tarefasRepositorio.findByDataInicioGreaterThan(filtro.getDataInicio());
        }

        return tarefasRepositorio.findAll();
    }

    public Tarefas atualizar(Long id, TarefasRequestDto tarefas){
        if(tarefasRepositorio.existsById(id)){
            Tarefas tarefasPersist = this.tarefasRequestDTOParaTarefas(tarefas);
            tarefasPersist.setId(id);

            return tarefasRepositorio.save(tarefasPersist);
        }

        throw new RuntimeException("Tarefa não encontrada");
    }

    public Tarefas criar(TarefasRequestDto tarefa){
        Tarefas tarefasPersist = this.tarefasRequestDTOParaTarefas(tarefa);

        return tarefasRepositorio.save(tarefasPersist);
    }

    public void deletar(Long id){
        if(tarefasRepositorio.existsById(id)){
            tarefasRepositorio.deleteById(id);
        }

        throw new RuntimeException("Tarefa não econtrada");
    }

    private Tarefas tarefasRequestDTOParaTarefas(TarefasRequestDto entrada){
        Tarefas saida = new Tarefas();
        saida.setNome(entrada.getNome());
        saida.setDescricao(entrada.getDescricao());
        saida.setDataInicio(entrada.getDataInicio());
        saida.setDataFinal(entrada.getDataFinal());
        saida.setAutor(entrada.getAutor());
        return saida;
    }
}
