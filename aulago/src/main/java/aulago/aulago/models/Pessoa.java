package aulago.aulago.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pessoa {
    
    @Id//Define o atributo id como chave primária
    @GeneratedValue (strategy = GenerationType.IDENTITY)//Define a estratégia de geração do id
    private Long id;
    @Column(length = 200, nullable = false) //Define a coluna como não nula e tamanho máximo de 200 caracteres
    private String nome;
    @Column(length = 11, nullable = false, unique = true) //Define a coluna como não nula, tamanho máximo de 11 caracteres e única
    private String cpf;
    @Column(length = 100, nullable = false) //Define a coluna como não nula e tamanho máximo de 100 caracteres
    private String email;
    @Column(length = 15, nullable = false) //Define a coluna como não nula e tamanho máximo de 15 caracteres
    private String telefone;
    @Column(nullable = false) //Define a coluna como não nula
    private String dataNascimento; //Formato YYYY-MM-DD
    @Column(length = 20, nullable = false) //Define a coluna como não nula e tamanho máximo de 20 caracteres
    private String genero;
    @Column(length = 8, nullable = false) //Define a coluna como não nula e tamanho máximo de 8 caracteres
    private String cep;
    @Column(length = 200, nullable = false) //Define a coluna como não nula e tamanho máximo de 200 caracteres
    private String endereco;
    @Column(length = 10, nullable = false) //Define a coluna como não nula e tamanho máximo de 10 caracteres
    private String numero;
    @Column(length = 100) //Define a coluna como tamanho máximo de 100 caracteres
    private String complemento;
    @Column(length = 100, nullable = false) //Define a coluna como não nula e tamanho máximo de 100 caracteres
    private String bairro;
    @Column(length = 100, nullable = false) //Define a coluna como não nula e tamanho máximo de 100 caracteres
    private String cidade;
    @Column(length = 2, nullable = false) //Define a coluna como não nula e tamanho máximo de 2 caracteres
    private String estado;
    private boolean professor;
    private boolean aluno;
    
    public Pessoa(Long id, String nome, String cpf, String email, String telefone, String dataNascimento, String genero,
            String cep, String endereco, String numero, String complemento, String bairro, String cidade, String estado,
            boolean professor, boolean aluno) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.genero = genero;
        this.cep = cep;
        this.endereco = endereco;
        this.numero = numero;
        this.complemento = complemento;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.professor = professor;
        this.aluno = aluno;
    }

    public Pessoa() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isProfessor() {
        return professor;
    }

    public void setProfessor(boolean professor) {
        this.professor = professor;
    }

    public boolean isAluno() {
        return aluno;
    }

    public void setAluno(boolean aluno) {
        this.aluno = aluno;
    }

    @Override
    public String toString() {
        String perfil = "";
        if (this.isProfessor()) {
            perfil = "Professor";
        } else if (this.isAluno()) {
            perfil = "Aluno";
        } else {
            perfil = "Não definido";
        }
        return "Usuário cadastrado com sucesso! [id=" + id + ", nome=" + nome + ", perfil=" + perfil + "]";
    }
    
    

}
