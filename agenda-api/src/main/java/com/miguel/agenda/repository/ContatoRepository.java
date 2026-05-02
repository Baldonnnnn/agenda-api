package com.miguel.agenda.repository;

import com.miguel.agenda.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContatoRepository extends JpaRepository<Contato, Long> {
    List<Contato> findByNomeContainingIgnoreCase(String nome);
    List<Contato> findByGrupoIgnoreCase(String grupo);
    List<Contato> findByFavoritoTrue();
}
