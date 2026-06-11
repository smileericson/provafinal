package br.com.senac.prova_api.services;
import br.com.senac.prova_api.dtos.ProvaDTO;
import br.com.senac.prova_api.dtos.ProvaFiltroDTO;
import br.com.senac.prova_api.entidades.Prova;
import br.com.senac.prova_api.repositorios.ProvaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProvaService {
    private ProvaRepositorio provaRepositorio;

    public ProvaService(ProvaRepositorio provaRepositorio) {this.provaRepositorio = provaRepositorio;}


    public List<Prova> listar(ProvaFiltroDTO filtro) {

        if (filtro != null && filtro.getTitulo() != null) {
            return provaRepositorio.findByTitulo(filtro.getTitulo());
        }

        return provaRepositorio.findAll();
    }

    public Prova criar(ProvaDTO prova) {
        Prova provaPersist = this.provaResquestDtoParaProva(prova);

        return provaRepositorio.save(provaPersist);
    }

    public Prova atualizar(Long id, ProvaDTO prova) {
        if(provaRepositorio.existsById(id)) {
            Prova provaPersist =
                    this.provaResquestDtoParaProva(prova);
            provaPersist.setId(id);

            return provaRepositorio.save(provaPersist);
        }

        throw new RuntimeException("Prova não encontrada");
    }

    public void deletar(Long id) {
        if(provaRepositorio.existsById(id)) {
            provaRepositorio.deleteById(id);
        }

        throw new RuntimeException("Prova não encontrada");
    }

    private Prova provaResquestDtoParaProva(
            ProvaDTO entrada) {
        Prova saida = new Prova();
        saida.setTitulo(entrada.getTitulo());
        saida.setMateria(entrada.getMateria());
        saida.setData(entrada.getData());

        return saida;
    }
    public Prova ListarById(Long id) {
        if (provaRepositorio.existsById(id)) {
            return provaRepositorio.findById(id).get();
        }

        throw new RuntimeException("Prova não existe");
    }
}