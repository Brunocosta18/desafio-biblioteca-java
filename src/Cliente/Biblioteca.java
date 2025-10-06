package Cliente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Biblioteca {
    // Listas para armazenar os dados, conforme a dica do desafio
    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // Scanner para leitura de entrada do usuário
    private Scanner scanner = new Scanner(System.in);

    // Construtor: Inicializa com dados predefinidos (o "cadastro inicial")
    public Biblioteca() {
        // 1. Cadastrar Autores (fixo)
        Autor autor1 = new Autor(1, "Clarice Lispector", LocalDate.of(1920, 12, 10));
        Autor autor2 = new Autor(2, "Machado de Assis", LocalDate.of(1839, 6, 21));
        autores.add(autor1);
        autores.add(autor2);

        // 2. Cadastrar Livros (fixo)
        // Livro 1 (Disponível)
        livros.add(new Livro(101, "A Hora da Estrela", autor1));
        // Livro 2 (Disponível)
        livros.add(new Livro(102, "Dom Casmurro", autor2));
        // Livro 3 (Indisponível - Apenas para teste, vamos marcar ele como emprestado já)
        Livro livro3 = new Livro(103, "Perto do Coração Selvagem", autor1);
        livro3.setDisponivel(false);
        livros.add(livro3);
    }

    // --- Funcionalidades ---

    public void listarLivrosDisponiveis() {
        // Usa Stream para filtrar apenas os livros onde disponivel é 'true'
        List<Livro> livrosDisponiveis = livros.stream()
                .filter(Livro::isDisponivel)
                .collect(Collectors.toList());

        if (livrosDisponiveis.isEmpty()) {
            System.out.println("\n--- NENHUM LIVRO DISPONÍVEL NO MOMENTO. ---\n");
            return;
        }

        System.out.println("\n--- LIVROS DISPONÍVEIS PARA EMPRÉSTIMO ---");
        for (Livro livro : livrosDisponiveis) {
            // Mostra o ID, Título e Autor
            System.out.println("ID: " + livro.getId() + " | Título: " + livro.getTitulo() + " | Autor: " + livro.getAutor().getNome());
        }
        System.out.println("----------------------------------------------\n");
    }

    public void realizarEmprestimo(int idLivro, String nomeUsuario) {
        // 1. Buscar o livro pelo ID
        Livro livroParaEmprestar = livros.stream()
                .filter(livro -> livro.getId() == idLivro)
                .findFirst() // Pega o primeiro que encontrar
                .orElse(null); // Retorna null se não encontrar

        // 2. Verificar se o livro existe
        if (livroParaEmprestar == null) {
            System.out.println("\nERRO: Livro com ID " + idLivro + " não encontrado.");
            return;
        }

        // 3. Verificar se o livro está disponível (Regra de Negócio)
        if (!livroParaEmprestar.isDisponivel()) {
            System.out.println("\nERRO: O livro '" + livroParaEmprestar.getTitulo() + "' já está emprestado.");
            return;
        }

        // 4. Realizar o Empréstimo
        livroParaEmprestar.setDisponivel(false); // Marca como indisponível

        // 5. Registrar o Empréstimo
        Emprestimo novoEmprestimo = new Emprestimo(livroParaEmprestar, nomeUsuario);
        emprestimos.add(novoEmprestimo);

        // 6. Mensagem de Sucesso
        System.out.println("\n✅ SUCESSO! O livro '" + livroParaEmprestar.getTitulo() + "' foi emprestado para " + nomeUsuario + " com sucesso!");
        System.out.println("----------------------------------------------\n");
    }

    // --- Loop de Interação Principal ---

    public void iniciarSistema() {
        System.out.println("📚 BEM-VINDO AO SISTEMA DE BIBLIOTECA DA ROCKETSEAT! 🚀");
        String resposta;

        // Loop principal
        do {
            System.out.print("Gostaria de ver os livros disponíveis? (SIM/NÃO): ");
            resposta = scanner.nextLine().trim().toUpperCase();

            if (resposta.equals("SIM")) {
                // 1. Mostrar Livros Disponíveis
                listarLivrosDisponiveis();

                // 2. Verificar se há livros para emprestar antes de pedir ID
                long countDisponiveis = livros.stream().filter(Livro::isDisponivel).count();

                if (countDisponiveis > 0) {
                    try {
                        // 3. Solicitar o ID do livro
                        System.out.print("Digite o ID do livro que deseja emprestar: ");
                        int idEmprestimo = scanner.nextInt();
                        scanner.nextLine(); // Consumir a nova linha

                        // 4. Solicitar o nome do usuário
                        System.out.print("Por favor, digite seu nome para o registro de empréstimo: ");
                        String nomeUsuario = scanner.nextLine();

                        // 5. Executar o empréstimo
                        realizarEmprestimo(idEmprestimo, nomeUsuario);

                    } catch (java.util.InputMismatchException e) {
                        System.out.println("\nAVISO: O ID inserido deve ser um número inteiro. Tente novamente.");
                        scanner.nextLine(); // Limpa o buffer do scanner em caso de erro
                    }
                }

            } else if (!resposta.equals("NÃO")) {
                // Mensagem para entradas inválidas, mas que não encerram o sistema
                System.out.println("\nOpção inválida. Por favor, digite SIM ou NÃO.\n");
            }

        } while (!resposta.equals("NÃO")); // Condição de saída do loop

        // Mensagem de encerramento do sistema
        System.out.println("\n--- APLICAÇÃO ENCERRADA. VOLTE SEMPRE! ---");
        scanner.close(); // Fechar o scanner
    }

    // Método principal para iniciar a aplicação
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.iniciarSistema();
    }
}