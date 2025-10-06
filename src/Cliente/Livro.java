package Cliente;

import java.time.LocalDateTime;

public class Livro {
    private int id;
    private String titulo;
    private Autor autor; // Objeto do tipo Autor
    private boolean disponivel; // Indica se pode ser emprestado
    private LocalDateTime dataCadastro;
    private LocalDateTime dataAtualizacao;

    // Construtor
    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true; // Por padrão, o livro é cadastrado como disponível
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
        this.dataAtualizacao = LocalDateTime.now(); // Atualiza a data de modificação
    }

    // Método para exibir o livro de forma amigável no console
    @Override
    public String toString() {
        return "ID: " + id + " | Título: " + titulo + " | Autor: " + autor.getNome() + " | Disponível: " + (disponivel ? "Sim" : "Não");
    }
}
