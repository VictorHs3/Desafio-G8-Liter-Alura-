package com.alura.literalura.service;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private ConsumoApi consumoApi;

    @Autowired
    private ConverteDados converteDados;

    private final String ENDERECO = "https://gutendex.com/books/?search=";

    public void buscarLivroPorTitulo(String titulo) {
        String json = consumoApi.obterDados(ENDERECO + titulo.replace(" ", "%20"));
        DadosResposta dadosResposta = converteDados.obterDados(json, DadosResposta.class);

        if (dadosResposta.resultados().isEmpty()) {
            System.out.println("Livro não encontrado!");
            return;
        }

        DadosLivro dadosLivro = dadosResposta.resultados().get(0);

        // Verificar se o livro já existe
        Optional<Livro> livroExistente = livroRepository.findByTituloContainingIgnoreCase(dadosLivro.titulo());
        if (livroExistente.isPresent()) {
            System.out.println("Este livro já está cadastrado no banco de dados!");
            System.out.println(livroExistente.get());
            return;
        }

        // Processar autor
        if (dadosLivro.autores().isEmpty()) {
            System.out.println("Livro sem autor cadastrado!");
            return;
        }

        DadosAutor dadosAutor = dadosLivro.autores().get(0);
        Optional<Autor> autorExistente = autorRepository.findByNomeContainingIgnoreCase(dadosAutor.nome());

        Autor autor;
        if (autorExistente.isPresent()) {
            autor = autorExistente.get();
        } else {
            autor = new Autor(dadosAutor);
            autor = autorRepository.save(autor);
        }

        // Criar e salvar livro
        Livro livro = new Livro(dadosLivro);
        livro.setAutor(autor);
        livro = livroRepository.save(livro);

        System.out.println("Livro adicionado com sucesso!");
        System.out.println(livro);
    }

    public void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAllWithAutor();
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado!");
            return;
        }

        System.out.println("\n========== LIVROS REGISTRADOS ==========");
        livros.forEach(System.out::println);
    }

    public void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAllWithLivros();
        
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor cadastrado!");
            return;
        }

        System.out.println("\n========== AUTORES REGISTRADOS ==========");
        autores.forEach(System.out::println);
    }

    public void listarAutoresVivosNoAno(Integer ano) {
        List<Autor> autores = autorRepository.findAutoresVivosNoAno(ano);
        
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor encontrado vivo no ano " + ano);
            return;
        }

        System.out.println("\n========== AUTORES VIVOS EM " + ano + " ==========");
        autores.forEach(System.out::println);
    }

    public void listarLivrosPorIdioma(String idioma) {
        List<Livro> livros = livroRepository.findByIdioma(idioma);
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado no idioma: " + idioma);
            return;
        }

        System.out.println("\n========== LIVROS EM " + idioma.toUpperCase() + " ==========");
        livros.forEach(System.out::println);
    }

    public void exibirEstatisticas() {
        List<Livro> livros = livroRepository.findAll();
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado para exibir estatísticas!");
            return;
        }

        System.out.println("\n========== ESTATÍSTICAS ==========");
        System.out.println("Total de livros cadastrados: " + livros.size());
        System.out.println("Total de autores cadastrados: " + autorRepository.count());
        
        // Top 10 livros mais baixados
        List<Livro> top10 = livroRepository.findTop10ByOrderByNumeroDownloadsDesc();
        System.out.println("\n--- TOP 10 LIVROS MAIS BAIXADOS ---");
        top10.forEach(l -> System.out.println(l.getTitulo() + " - " + l.getNumeroDownloads() + " downloads"));
    }
}
