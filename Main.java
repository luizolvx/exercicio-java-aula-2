import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = Arrays.asList(
            new Produto("Smartphone", 1200.0, "Eletrônicos"),
            new Produto("Notebook", 3500.0, "Eletrônicos"),
            new Produto("Fone Bluetooth", 150.0, "Eletrônicos"),
            new Produto("Java Efetivo", 90.0, "Livros"),
            new Produto("Clean Code", 120.0, "Livros"),
            new Produto("Monitor 24'", 800.0, "Eletrônicos"),
            new Produto("O Senhor dos Anéis", 70.0, "Livros"),
            new Produto("Teclado Mecânico", 300.0, "Eletrônicos")
        );

        System.out.println("--- Item A: Eletrônicos ---");
        for (Produto p : produtos) {
            if (p.getCategoria().equals("Eletrônicos")) {
                System.out.println("For: " + p.getNome());
            }
        }
        // 
        produtos.stream()
                .filter(p -> p.getCategoria().equals("Eletrônicos"))
                .forEach(p -> System.out.println("Stream: " + p.getNome()));

        // B: Preços > 500
        System.out.println("\n--- Item B: Preços > 500 ---");
        List<Double> precosAltos = produtos.stream()
                .filter(p -> p.getPreco() > 500.0)
                .map(Produto::getPreco)
                .collect(Collectors.toList());
        System.out.println(precosAltos);

        // C: Total Livros
        double totalLivros = produtos.stream()
                .filter(p -> p.getCategoria().equals("Livros"))
                .mapToDouble(Produto::getPreco)
                .sum();
        System.out.println("\n--- Item C: Total Livros: R$ " + totalLivros);

        // E: Testando buscarProdutoPorNome
        System.out.println("\n--- Item E: Teste de Busca ---");
        
        // Caso existe
        buscarProdutoPorNome(produtos, "Smartphone")
            .ifPresent(p -> System.out.println("Achou: " + p));

        // Caso NÃO existe lança exception
        try {
            buscarProdutoPorNome(produtos, "iPhone 15")
                .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));
        } catch (RuntimeException e) {
            System.err.println("Erro esperado: " + e.getMessage());
        }

        //F: Mapear Nomes
        System.out.println("\n--- Item F: Lista de Nomes ---");
        // Usando Lambda
        List<String> nomesLambda = produtos.stream()
                .map(p -> p.getNome())
                .collect(Collectors.toList());
        
        // Usando Method Reference (Refatorado)
        List<String> nomesRef = produtos.stream()
                .map(Produto::getNome)
                .collect(Collectors.toList());
        
        System.out.println(nomesRef);
    }

    // D: Método com Optional
    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}