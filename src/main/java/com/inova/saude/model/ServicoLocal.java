package com.inova.saude.model;

public class ServicoLocal {
    private int id;
    private String nome;
    private String endereco;
    private String telefone;
    private String tipoServico;

    public ServicoLocal(int id, String nome, String endereco, String telefone, String tipoServico) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.tipoServico = tipoServico;
    }

    public ServicoLocal(String nome, String endereco, String telefone, String tipoServico) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.tipoServico = tipoServico;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(String tipoServico) {
        this.tipoServico = tipoServico;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nome: " + nome + ", Tipo: " + tipoServico + "\nEndereço: " + endereco + ", Telefone: " + telefone;
    }
}
