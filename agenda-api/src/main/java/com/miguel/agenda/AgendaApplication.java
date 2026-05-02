package com.miguel.agenda;

import com.miguel.agenda.model.Contato;
import com.miguel.agenda.repository.ContatoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AgendaApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgendaApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(ContatoRepository repo) {
        return args -> {
            repo.save(new Contato("João Silva", "(11) 99999-1111", "joao@email.com", "Trabalho", "Desenvolvedor Java"));
            repo.save(new Contato("Maria Santos", "(11) 98888-2222", "maria@email.com", "Amigos", "Designer"));
            repo.save(new Contato("Pedro Costa", "(11) 97777-3333", "pedro@email.com", "Família", "Irmão"));
            repo.save(new Contato("Ana Lima", "(11) 96666-4444", "ana@email.com", "Trabalho", "Gerente de Projetos"));
        };
    }
}
