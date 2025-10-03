package Livraria;

public class Main_Livraria {
	    public static void main(String[] args) {
	        Biblioteca biblioteca = new Biblioteca();

	   Usuario aluno1 = new Aluno(1, "Adriely", "drix@email");
	   Usuario prof1 = new Professor(2, "Letícia", "leeh@email");

	    biblioteca.cadastrarUsuario(aluno1);
	    biblioteca.cadastrarUsuario(prof1);
	        
	        biblioteca.adicionarLivro(new Livro("001", "É Assim Que Acaba", "Colleen Hoover"));
	        biblioteca.adicionarLivro(new Livro("002", "É Assim Que Começa", "Colleen Hoover"));
	        biblioteca.adicionarLivro(new Livro("003", "Quarta Asa", "Rebecca Yarros"));
	        biblioteca.adicionarLivro(new Livro("004", "Tempestade de Onix ", "Rebecca Yarros"));

	    biblioteca.emprestarLivro(aluno1, "001"); 
	    biblioteca.emprestarLivro(aluno1, "002"); 
	    biblioteca.emprestarLivro(aluno1, "003"); 
	    biblioteca.emprestarLivro(prof1, "001"); 

	        biblioteca.devolverLivro(aluno1, "001"); 
	        biblioteca.emprestarLivro(prof1, "001"); 
	    }
	}
 