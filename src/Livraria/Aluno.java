package Livraria;

public class Aluno extends Usuario {
    public Aluno(int i, String n, String e) {
        super(i, n, e);
    }

    public int getLimiteEmprestimos() {
        return 2;
    }
}
