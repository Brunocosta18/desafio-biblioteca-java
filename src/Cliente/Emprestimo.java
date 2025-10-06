package Cliente;

import java.time.LocalDateTime;

public class Emprestimo {
    private Livro livro;
    private String nomeUsuario; // Nome de quem pegou emprestado
    private LocalDateTime dataEmprestimo;

    // Construtor
    public Emprestimo(Livro livro, String nomeUsuario) {
        this.livro = livro;
        this.nomeUsuario = nomeUsuario;
        this.dataEmprestimo = LocalDateTime.now();
    }

    // toString para registro
    @Override
    public String toString() {
        return "Livro: " + livro.getTitulo() + " | Emprestado para: " + nomeUsuario + " | Data: " + dataEmprestimo;
    }
}
