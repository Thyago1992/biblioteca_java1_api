package aplicacao;

import modelo.Item;

public class Teste {

	public static void main(String[] args) {
		
		Item livro = new modelo.Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "Fantasia", 1216);
		Item revista = new modelo.Revista("National Geographic", "Vários Autores", "Ciência", 2);
		Item album = new modelo.Album("Thriller", "Michael Jackson", "Pop", 9);
		
		System.out.println(livro.toString());
		System.out.println();
		System.out.println(revista.toString());
		System.out.println();
		System.out.println(album.toString());

	}
	

}
