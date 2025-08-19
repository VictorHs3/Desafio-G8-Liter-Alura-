package com.alura.literalura;

import com.alura.literalura.service.ConsumoApi;
import com.alura.literalura.service.ConverteDados;
import com.alura.literalura.model.DadosResposta;

public class ApiTest {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE DE CONEXÃO COM API GUTENDEX ===\n");
        
        ConsumoApi consumoApi = new ConsumoApi();
        ConverteDados converteDados = new ConverteDados();
        
        try {
            // Teste 1: Buscar "Dom Casmurro"
            System.out.println("🔍 Testando busca por 'Dom Casmurro'...");
            String endereco1 = "https://gutendx.com/books/?search=Dom%20Casmurro";
            String json1 = consumoApi.obterDados(endereco1);
            
            if (json1 != null && !json1.isEmpty()) {
                System.out.println("✅ Resposta recebida da API!");
                System.out.println("📄 Tamanho da resposta: " + json1.length() + " caracteres");
                
                DadosResposta resposta1 = converteDados.obterDados(json1, DadosResposta.class);
                System.out.println("📚 Livros encontrados: " + resposta1.resultados().size());
                
                if (!resposta1.resultados().isEmpty()) {
                    System.out.println("📖 Primeiro resultado: " + resposta1.resultados().get(0).titulo());
                }
            } else {
                System.out.println("❌ Nenhuma resposta recebida!");
            }
            
            System.out.println("\n" + "=".repeat(50) + "\n");
            
            // Teste 2: Buscar "Emma"
            System.out.println("🔍 Testando busca por 'Emma'...");
            String endereco2 = "https://gutendx.com/books/?search=Emma";
            String json2 = consumoApi.obterDados(endereco2);
            
            if (json2 != null && !json2.isEmpty()) {
                System.out.println("✅ Resposta recebida da API!");
                System.out.println("📄 Tamanho da resposta: " + json2.length() + " caracteres");
                
                DadosResposta resposta2 = converteDados.obterDados(json2, DadosResposta.class);
                System.out.println("📚 Livros encontrados: " + resposta2.resultados().size());
                
                if (!resposta2.resultados().isEmpty()) {
                    System.out.println("📖 Primeiro resultado: " + resposta2.resultados().get(0).titulo());
                    if (!resposta2.resultados().get(0).autores().isEmpty()) {
                        System.out.println("✍️ Autor: " + resposta2.resultados().get(0).autores().get(0).nome());
                    }
                }
            } else {
                System.out.println("❌ Nenhuma resposta recebida!");
            }
            
            System.out.println("\n🎉 TESTE CONCLUÍDO COM SUCESSO!");
            
        } catch (Exception e) {
            System.out.println("❌ ERRO durante o teste:");
            System.out.println("🔥 " + e.getClass().getSimpleName() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}
