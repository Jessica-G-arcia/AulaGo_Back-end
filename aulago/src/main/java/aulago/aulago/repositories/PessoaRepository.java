package aulago.aulago.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import aulago.aulago.models.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class PessoaRepository {

    @Autowired //Injeção de dependência do EntityManager
    private EntityManager entityManager;

    @Transactional
    public Pessoa salvar(Pessoa pessoa) {
        pessoa = entityManager.merge(pessoa); // Persiste o curso no banco de dados
        return pessoa; // Retorna o curso salvo
    }

    public List<Pessoa> obterTodos() {
        return entityManager.createQuery("from Pessoa", Pessoa.class).getResultList();
    }
    
}
