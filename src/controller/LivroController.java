package controller;

import model.Livro;
import DAO.LivroDAO;
import java.util.List;

public class LivroController {
    private LivroDAO livroDAO = new LivroDAO();

    public LivroController() {
        this.livroDAO = new LivroDAO();
    }

    public boolean cadastrarLivro(String titulo, int ano, String autor) {
        if (titulo == null || titulo.equals("") || autor == null || autor.equals("")) {
            System.out.println("Erro ao cadastrar livro");
            return false;
        }
        Livro livro = new Livro();
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setAnopublicacao(ano);
        boolean resultado = livroDAO.save(livro);

        return resultado;
    }


    public List<Livro> listarLivros() {

        return livroDAO.list();
    }

    public boolean excluirLivro(int id) {
        boolean resultado = livroDAO.delete(id);
        return resultado;
    }

    public Livro buscarLivro(int id) {
        Livro livro = null;

        livro = livroDAO.search(id);

        return livro;
    }


    public boolean atualizarLivro(int id, String novoTitulo, int novoAno, String novoAutor) {
        boolean resultado = livroDAO.update(id, novoTitulo,novoAutor, novoAno);
        return resultado;
    }
}

