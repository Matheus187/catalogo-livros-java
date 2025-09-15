package app;


import controller.LivroController;
import java.util.Scanner;
import java.util.List;
import model.Livro;

public class Main {
    public static void main(String[] args) {
        LivroController livroController = new LivroController();
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("--- CATÁLOGO DE LIVROS ---");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Excluir Livro");
            System.out.println("4. Editar Livro");
            System.out.println("5. Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Digite o nome do livro: ");
                    String tituloLivro = scanner.nextLine();
                    System.out.println("Digite o ano do livro: ");
                    int anoLivro = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Digite o autor do livro: ");
                    String autorLivro = scanner.nextLine();

                    if (livroController.cadastrarLivro(tituloLivro, anoLivro, autorLivro)){
                        System.out.println("Livro cadastrado com sucesso!");
                    }else {
                        System.out.println("Erro ao cadastrar livro!");
                    }

                    break;
                case 2:
                    List<Livro> livros = livroController.listarLivros();
                    System.out.println("\n--- LISTA DE LIVROS ---");
                    for (Livro livro : livros) {
                        System.out.println("ID: " + livro.getId() + " | Título: " + livro.getTitulo() + " | Autor: " + livro.getAutor());
                    }
                    break;
                case 3:
                    System.out.println("Digite o código do Livro para excluir: ");
                    int idParaExcluir = scanner.nextInt();
                    scanner.nextLine();

                    if(livroController.excluirLivro(idParaExcluir)){
                        System.out.println("Livro excluido com sucesso!");
                    }else{
                        System.out.println("Erro ao excluir o livro. Verifique se o código existe.");
                    }
                    break;
                case 4:
                    System.out.print("Digite o código do Livro que deseja editar: ");
                    int ediLivro = scanner.nextInt();
                    scanner.nextLine();

                    Livro livroParaEditar = livroController.buscarLivro(ediLivro);

                    if (livroParaEditar != null) {
                        System.out.println("Livro encontrado: " + livroParaEditar.getTitulo());
                        System.out.print("Digite o novo nome do livro: ");
                        String tituloLivro2 = scanner.nextLine();

                        System.out.print("Digite o novo ano do livro: ");
                        int anoLivro2 = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Digite o novo autor do livro: ");
                        String autorLivro2 = scanner.nextLine();

                        livroController.atualizarLivro(ediLivro, tituloLivro2, anoLivro2, autorLivro2);
                        System.out.println("Livro atualizado com sucesso!");

                    } else {
                        System.out.println("Livro não encontrado com o código informado.");
                    }
                    break;
                case 5:
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
    }
}
