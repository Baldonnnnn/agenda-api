package com.miguel.agenda.dto;

import com.miguel.agenda.model.Contato;
import jakarta.validation.constraints.*;

public class ContatoDTO {
    private Long id;
    @NotBlank private String nome;
    @NotBlank private String telefone;
    @Email private String email;
    private String grupo;
    private String observacao;
    private boolean favorito;

    public ContatoDTO() {}
    public ContatoDTO(Contato c) {
        this.id = c.getId();
        this.nome = c.getNome();
        this.telefone = c.getTelefone();
        this.email = c.getEmail();
        this.grupo = c.getGrupo();
        this.observacao = c.getObservacao();
        this.favorito = c.isFavorito();
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public boolean isFavorito() { return favorito; }
    public void setFavorito(boolean favorito) { this.favorito = favorito; }
}
