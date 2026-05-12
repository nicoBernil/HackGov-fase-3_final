package br.com.fiap.hackgov.model;

import java.time.LocalDateTime;

public class Cidadao {

    private int id;
    private String nome;
    private String cpf;
    private String email;
    private String senha;
    private String telefone;
    private LocalDateTime dataCadastro;

    public Cidadao() {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
        this.telefone = telefone;
        this.dataCadastro = LocalDateTime.now();
    }

    public int getId(){return id;}

    public void setId(int id){this.id = id;}

    public String getNome() {return nome;}

    public void setNome(String nome) {this.nome = nome;}

    public String getCpf() {return cpf;}

    public void setCpf(String cpf) {this.cpf = cpf;}

    public String getEmail() {return email;}

    public void setEmail(String email) {this.email = email;}

    public String getSenha() {return senha;}

    public void setSenha(String senha) {this.senha = senha;}

    public String getTelefone() {return telefone;}

    public void setTelefone(String telefone) {this.telefone = telefone;}

    public LocalDateTime getDataCadastro() {return dataCadastro;}

    public void setDataCadastro(LocalDateTime dataCadastro) {this.dataCadastro = dataCadastro;}

}
