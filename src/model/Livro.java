package model;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private int anopublicacao;

    public Livro(int id, String titulo, String autor, int anopublicacao) {
        setTitulo(titulo);
        setAutor(autor);
        setAnopublicacao(anopublicacao);
        setId(id);
    }

    public Livro(){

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

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnopublicacao() {
        return anopublicacao;
    }

    public void setAnopublicacao(int anopublicacao) {
        this.anopublicacao = anopublicacao;
    }


}
