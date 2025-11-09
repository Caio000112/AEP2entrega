package com.inova.saude.model;

public class InformacaoSaude {
    private int id;
    private String titulo;
    private String conteudo;
    private String topico;

    public InformacaoSaude(int id, String titulo, String conteudo, String topico) {
        this.id = id;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.topico = topico;
    }

    public InformacaoSaude(String titulo, String conteudo, String topico) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.topico = topico;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getTopico() {
        return topico;
    }

    public void setTopico(String topico) {
        this.topico = topico;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Título: " + titulo + ", Tópico: " + topico + "\nConteúdo: " + conteudo;
    }
}
