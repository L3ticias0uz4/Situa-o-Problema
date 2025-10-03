package Livraria;

public class Professor extends Usuario {
    public Professor(int i, String n, String e) {
        super(i, n, e);
    }

    public int getLimiteEmprestimos() {
        return 5;
    }
}
