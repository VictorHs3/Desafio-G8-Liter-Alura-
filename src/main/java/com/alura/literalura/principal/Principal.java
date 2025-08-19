package com.alura.literalura.principal;

import com.alura.literalura.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.Scanner;

@Component
public class Principal {

    @Autowired
    private LivroService livroService;

    private Scanner leitura = new Scanner(System.in);

    public void exibeMenu() {
        var opcao = -1;
        
        while (opcao != 0) {
            var menu = """
                    
                    ===============================================
                    ******* BEM-VINDO AO LITERALURA! *******
                    ===============================================
                    
                    Escolha o número de sua opção:
                    
                    1- Buscar livro pelo título
                    2- Listar livros registrados  
                    3- Listar autores registrados
                    4- Listar autores vivos em um determinado ano
                    5- Listar livros em um determinado idioma
                    6- Exibir estatísticas
                    
                    0- Sair
                    ===============================================
                    """;

            System.out.println(menu);
            
            try {
                opcao = leitura.nextInt();
                leitura.nextLine(); // Consumir quebra de linha

                switch (opcao) {
                    case 1:
                        buscarLivroPeloTitulo();
                        break;
                    case 2:
                        listarLivrosRegistrados();
                        break;
                    case 3:
                        listarAutoresRegistrados();
                        break;
                    case 4:
                        listarAutoresVivosNoAno();
                        break;
                    case 5:
                        listarLivrosPorIdioma();
                        break;
                    case 6:
                        exibirEstatisticas();
                        break;
                    case 0:
                        System.out.println("\nObrigado por usar o LiterAlura! Até mais! 📚");
                        break;
                    default:
                        System.out.println("\nOpção inválida! Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nPor favor, digite um número válido!");
                leitura.nextLine(); // Limpar buffer
                opcao = -1; // Manter no loop
            }
        }
    }

    private void buscarLivroPeloTitulo() {
        System.out.println("\nInsira o nome do livro que você deseja procurar:");
        var tituloLivro = leitura.nextLine();
        
        if (tituloLivro.trim().isEmpty()) {
            System.out.println("Título não pode estar vazio!");
            return;
        }
        
        System.out.println("\nBuscando livro: " + tituloLivro);
        System.out.println("Aguarde...");
        
        livroService.buscarLivroPorTitulo(tituloLivro);
    }

    private void listarLivrosRegistrados() {
        livroService.listarLivrosRegistrados();
    }

    private void listarAutoresRegistrados() {
        livroService.listarAutoresRegistrados();
    }

    private void listarAutoresVivosNoAno() {
        System.out.println("\nInsira o ano que deseja pesquisar:");
        
        try {
            var ano = leitura.nextInt();
            leitura.nextLine(); // Consumir quebra de linha
            
            if (ano < 0 || ano > 2024) {
                System.out.println("Ano inválido! Digite um ano entre 0 e 2024.");
                return;
            }
            
            livroService.listarAutoresVivosNoAno(ano);
        } catch (InputMismatchException e) {
            System.out.println("Por favor, digite um ano válido!");
            leitura.nextLine(); // Limpar buffer
        }
    }

    private void listarLivrosPorIdioma() {
        var menuIdiomas = """
                
                Insira o idioma para realizar a busca:
                
                es - Espanhol
                en - Inglês  
                fr - Francês
                pt - Português
                
                """;
        
        System.out.println(menuIdiomas);
        var idioma = leitura.nextLine().trim().toLowerCase();
        
        if (!idioma.matches("^(es|en|fr|pt)$")) {
            System.out.println("Idioma inválido! Use: es, en, fr ou pt");
            return;
        }
        
        livroService.listarLivrosPorIdioma(idioma);
    }

    private void exibirEstatisticas() {
        livroService.exibirEstatisticas();
    }
}
