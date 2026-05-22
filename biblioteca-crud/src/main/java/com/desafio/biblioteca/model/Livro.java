package com.desafio.biblioteca.model;

public class Livro {
    private int id;
    private String titulo;
    private int anoPublicacao;
    private int autorId;
    private String nomeAutor;

    public Livro() {
    }

    public Livro(String titulo, int anoPublicacao, int autorId) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autorId = autorId;
    }

    public Livro(int id, String titulo, int anoPublicacao, int autorId, String nomeAutor) {
        this.id = id;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autorId = autorId;
        this.nomeAutor = nomeAutor;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public int getAutorId() {
        return autorId;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public void setAutorId(int autorId) {
        this.autorId = autorId;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Título: " + titulo +
                " | Ano: " + anoPublicacao +
                " | Autor: " + nomeAutor +
                " | ID Autor: " + autorId;
    }
}
