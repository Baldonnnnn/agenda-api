package com.miguel.agenda.service;

import com.miguel.agenda.dto.ContatoDTO;
import com.miguel.agenda.exception.ResourceNotFoundException;
import com.miguel.agenda.model.Contato;
import com.miguel.agenda.repository.ContatoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContatoService {

    private final ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository) {
        this.contatoRepository = contatoRepository;
    }

    public List<ContatoDTO> listar(String nome, String grupo) {
        if (nome != null) return contatoRepository.findByNomeContainingIgnoreCase(nome).stream().map(ContatoDTO::new).collect(Collectors.toList());
        if (grupo != null) return contatoRepository.findByGrupoIgnoreCase(grupo).stream().map(ContatoDTO::new).collect(Collectors.toList());
        return contatoRepository.findAll().stream().map(ContatoDTO::new).collect(Collectors.toList());
    }

    public List<ContatoDTO> favoritos() {
        return contatoRepository.findByFavoritoTrue().stream().map(ContatoDTO::new).collect(Collectors.toList());
    }

    public ContatoDTO buscarPorId(Long id) {
        return new ContatoDTO(findById(id));
    }

    @Transactional
    public ContatoDTO criar(ContatoDTO dto) {
        Contato contato = new Contato(dto.getNome(), dto.getTelefone(), dto.getEmail(), dto.getGrupo(), dto.getObservacao());
        return new ContatoDTO(contatoRepository.save(contato));
    }

    @Transactional
    public ContatoDTO atualizar(Long id, ContatoDTO dto) {
        Contato contato = findById(id);
        contato.setNome(dto.getNome());
        contato.setTelefone(dto.getTelefone());
        contato.setEmail(dto.getEmail());
        contato.setGrupo(dto.getGrupo());
        contato.setObservacao(dto.getObservacao());
        return new ContatoDTO(contatoRepository.save(contato));
    }

    @Transactional
    public ContatoDTO toggleFavorito(Long id) {
        Contato contato = findById(id);
        contato.setFavorito(!contato.isFavorito());
        return new ContatoDTO(contatoRepository.save(contato));
    }

    @Transactional
    public void deletar(Long id) {
        if (!contatoRepository.existsById(id)) throw new ResourceNotFoundException("Contato não encontrado com id: " + id);
        contatoRepository.deleteById(id);
    }

    private Contato findById(Long id) {
        return contatoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Contato não encontrado com id: " + id));
    }
}
