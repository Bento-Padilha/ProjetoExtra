package com.desafio.biblioteca;

import com.desafio.biblioteca.model.Autor;
import com.desafio.biblioteca.model.Endereco;
import com.desafio.biblioteca.model.Livro;
import com.desafio.biblioteca.repository.AutorRepository;
import com.desafio.biblioteca.repository.LivroRepository;
import com.desafio.biblioteca.service.ViaCepService;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AutorRepository autorRepository = new AutorRepository();
    private static final LivroRepository livroRepository = new LivroRepository();
    private static final ViaCepService viaCepService = new ViaCepService();

    public static void main(String[] args) {
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarAutor();
                case 2 -> listarAutores();
                case 3 -> atualizarAutor();
                case 4 -> excluirAutor();
                case 5 -> cadastrarLivro();
                case 6 -> listarLivros();
                case 7 -> atualizarLivro();
                case 8 -> excluirLivro();
                case 9 -> buscarCep();
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
        System.out.println("1 - Cadastrar autor");
        System.out.println("2 - Listar autores");
        System.out.println("3 - Atualizar autor");
        System.out.println("4 - Excluir autor");
        System.out.println("5 - Cadastrar livro");
        System.out.println("6 - Listar livros");
        System.out.println("7 - Atualizar livro");
        System.out.println("8 - Excluir livro");
        System.out.println("9 - Buscar endereço por CEP");
        System.out.println("0 - Sair");
    }

    private static void cadastrarAutor() {
        System.out.println("\n--- Cadastro de Autor ---");
        String nome = lerTexto("Nome: ");
        String nacionalidade = lerTexto("Nacionalidade: ");

        if (nome.isBlank() || nacionalidade.isBlank()) {
            System.out.println("Nome e nacionalidade são obrigatórios.");
            return;
        }

        autorRepository.cadastrar(new Autor(nome, nacionalidade));
    }

    private static void listarAutores() {
        System.out.println("\n--- Lista de Autores ---");
        var autores = autorRepository.listar();

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor cadastrado.");
            return;
        }

        autores.forEach(System.out::println);
    }

    private static void atualizarAutor() {
        System.out.println("\n--- Atualização de Autor ---");
        listarAutores();

        int id = lerInteiro("ID do autor que deseja atualizar: ");
        if (!autorRepository.existePorId(id)) {
            System.out.println("Autor não encontrado.");
            return;
        }

        String nome = lerTexto("Novo nome: ");
        String nacionalidade = lerTexto("Nova nacionalidade: ");

        if (nome.isBlank() || nacionalidade.isBlank()) {
            System.out.println("Nome e nacionalidade são obrigatórios.");
            return;
        }

        autorRepository.atualizar(new Autor(id, nome, nacionalidade));
    }

    private static void excluirAutor() {
        System.out.println("\n--- Exclusão de Autor ---");
        listarAutores();

        int id = lerInteiro("ID do autor que deseja excluir: ");
        autorRepository.excluir(id);
    }

    private static void cadastrarLivro() {
        System.out.println("\n--- Cadastro de Livro ---");
        String titulo = lerTexto("Título: ");
        int ano = lerInteiro("Ano de publicação: ");

        listarAutores();
        int autorId = lerInteiro("ID do autor: ");

        if (titulo.isBlank()) {
            System.out.println("Título é obrigatório.");
            return;
        }

        if (ano <= 0) {
            System.out.println("Ano inválido.");
            return;
        }

        if (!autorRepository.existePorId(autorId)) {
            System.out.println("Autor informado não existe.");
            return;
        }

        livroRepository.cadastrar(new Livro(titulo, ano, autorId));
    }

    private static void listarLivros() {
        System.out.println("\n--- Lista de Livros ---");
        var livros = livroRepository.listar();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        livros.forEach(System.out::println);
    }

    private static void atualizarLivro() {
        System.out.println("\n--- Atualização de Livro ---");
        listarLivros();

        int id = lerInteiro("ID do livro que deseja atualizar: ");
        String titulo = lerTexto("Novo título: ");
        int ano = lerInteiro("Novo ano de publicação: ");

        listarAutores();
        int autorId = lerInteiro("Novo ID do autor: ");

        if (titulo.isBlank()) {
            System.out.println("Título é obrigatório.");
            return;
        }

        if (ano <= 0) {
            System.out.println("Ano inválido.");
            return;
        }

        if (!autorRepository.existePorId(autorId)) {
            System.out.println("Autor informado não existe.");
            return;
        }

        livroRepository.atualizar(new Livro(id, titulo, ano, autorId));
    }

    private static void excluirLivro() {
        System.out.println("\n--- Exclusão de Livro ---");
        listarLivros();

        int id = lerInteiro("ID do livro que deseja excluir: ");
        livroRepository.excluir(id);
    }

    private static void buscarCep() {
        System.out.println("\n--- Consulta de CEP ---");
        String cep = lerTexto("Digite o CEP: ");

        try {
            Endereco endereco = viaCepService.buscarEndereco(cep);
            System.out.println("\nEndereço encontrado:");
            System.out.println(endereco);
        } catch (Exception e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }
}
