package Livraria;

public abstract class Usuario {
    int id;
    String nome;
    String email;

    public Usuario(int i, String n, String e) {
        id = i;
        nome = n;
        email = e;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    public abstract int getLimiteEmprestimos();

    public String toString() {
        return nome + " (" + this.getClass().getSimpleName() + ")";
    }
}
