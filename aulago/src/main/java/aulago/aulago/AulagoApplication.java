package aulago.aulago;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import aulago.aulago.models.Pessoa;
import aulago.aulago.repositories.PessoaRepository;

@SpringBootApplication
public class AulagoApplication {

	@Bean
	public CommandLineRunner init(@Autowired PessoaRepository pessoaRepository) {
		return args -> {
			pessoaRepository.salvar(
			new Pessoa(null, "Rodrigo Marins Alves", "21974587523", "rodrigo.malves@gmail.com", "15996459980", "1986-04-12", "Masculino", 
            "18053180","Rua Lemos de Barros", "12",null, "Maria Antonia Prado", "Salto de Pirapora", "SP" , true, false));
			pessoaRepository.salvar(
			new Pessoa(null, "Jussara Rodrigues Alves", "21872567540", "jus.sa.raalves@gmail.com", "15996459985", "1988-07-29", "Feminino", 
            "18053180","Rua Lemos de Barros", "12",null, "Maria Antonia Prado", "Salto de Pirapora", "SP" , false, true));
			List<Pessoa> listaPessoas = pessoaRepository.obterTodos();
			listaPessoas.forEach(System.out::println);
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(AulagoApplication.class, args);
	}

}
