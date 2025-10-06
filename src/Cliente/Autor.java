package Cliente;


    import java.time.LocalDate;

    public class Autor {
        private int id;
        private String nome;
        private LocalDate dataNascimento;

        // Construtor
        public Autor(int id, String nome, LocalDate dataNascimento) {
            this.id = id;
            this.nome = nome;
            this.dataNascimento = dataNascimento;
        }

        // Getters (para o nosso caso, apenas o nome é o mais relevante para exibição)
        public String getNome() {
            return nome;
        }

        // toString para facilitar a visualização do objeto
        @Override
        public String toString() {
            return nome;
        }
    }

