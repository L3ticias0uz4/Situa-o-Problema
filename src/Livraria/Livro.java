package Livraria;

public class Livro implements Imprestavel {
    String codigo;
    String titulo;
    String autor;
    String status; 
    Usuario emprestadoPara;

    public Livro(String c, String t, String a) {
        codigo = c;
        titulo = t;
        autor = a;
        status = "DISPONÍVEL";
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getStatus() { return status; }

    public void emprestar(Usuario u) {
        if (status == "EMPRESTADO") {
            System.out.println("Livro já está emprestado!");
        } else {
            status = "EMPRESTADO";
            emprestadoPara = u;
            System.out.println("Livro emprestado: " + titulo + " para " + u.getNome());
        }
    }

    public void devolver() {
        if (status == "DISPONÍVEL") {
            System.out.println("Este livro já está disponível.");
        } else {
            status = "DISPONÍVEL";
            emprestadoPara = null;
            System.out.println("Livro devolvido: " + titulo);
        }
    }

    public String toString() {
        return "[" + codigo + "] " + titulo + " - " + autor + " (" + status + ")";
    }
}
