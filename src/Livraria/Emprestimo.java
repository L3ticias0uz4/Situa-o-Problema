package Livraria;

public class Emprestimo {
    Livro livro;
    Usuario usuario;
    String dataEmprestimo;
    String dataDevolucao;

    public Emprestimo(Livro l, Usuario u, String d1, String d2) {
        livro = l;
        usuario = u;
        dataEmprestimo = d1;
        dataDevolucao = d2;
    }

    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }

    public String toString() {
        return usuario.getNome() + " pegou \"" + livro.getTitulo() + "\" em " + dataEmprestimo + " (devolver até " + dataDevolucao + ")";
    }
}
