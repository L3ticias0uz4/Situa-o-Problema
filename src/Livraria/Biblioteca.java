package Livraria;

public class Biblioteca {
    Livro[] livros = new Livro[10];
    Usuario[] usuarios = new Usuario[10];
    Emprestimo[] emprestimos = new Emprestimo[20];
    int qntLivros = 0;
    int qntUsuarios = 0;
    int qntEmprestimos = 0;

    public void cadastrarUsuario(Usuario u) {
        usuarios[qntUsuarios] = u;
        qntUsuarios++;
        System.out.println("Usuário cadastrado: " + u);
    }

    public void adicionarLivro(Livro l) {
        livros[qntLivros] = l;
        qntLivros++;
        System.out.println("Livro cadastrado: " + l);
    }

    public void emprestarLivro(Usuario u, String codigo) {
        Livro livro = buscarLivro(codigo);
        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return;
        }

        int cont = 0;
        for (int i = 0; i < qntEmprestimos; i++) {
            if (emprestimos[i] != null && emprestimos[i].getUsuario() == u) {
                cont++;
            }
        }

        if (cont >= u.getLimiteEmprestimos()) {
            System.out.println("Usuário já atingiu o limite!");
            return;
        }

        if (livro.getStatus() == "EMPRESTADO") {
            System.out.println("Livro indisponível!");
        } else {
            livro.emprestar(u);
            Emprestimo emp = new Emprestimo(livro, u, "01/10/2025", "08/10/2025");
            emprestimos[qntEmprestimos] = emp;
            qntEmprestimos++;
            System.out.println("Empréstimo registrado: " + emp);
        }
    }

    public void emprestarLivro(int id, String codigo) {
        Usuario u = buscarUsuario(id);
        if (u != null) {
            emprestarLivro(u, codigo);
        } else {
            System.out.println("Usuário não encontrado!");
        }
    }

    public void devolverLivro(Usuario u, String codigo) {
        Livro livro = buscarLivro(codigo);
        if (livro != null && livro.getStatus() == "EMPRESTADO") {
            livro.devolver();
            for (int i = 0; i < qntEmprestimos; i++) {
                if (emprestimos[i] != null && emprestimos[i].getLivro() == livro) {
                    emprestimos[i] = null;
                    break;
                }
            }
        } else {
            System.out.println("Livro não está emprestado!");
        }
    }

    private Livro buscarLivro(String codigo) {
        for (int i = 0; i < qntLivros; i++) {
            if (livros[i].getCodigo() == codigo) {
                return livros[i];
            }
        }
        return null;
    }

    private Usuario buscarUsuario(int id) {
        for (int i = 0; i < qntUsuarios; i++) {
            if (usuarios[i].getId() == id) {
                return usuarios[i];
            }
        }
        return null;
    }
}
