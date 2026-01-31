package modelo;

public class Livro extends Item {
	
	private int numeroPaginas;

	public Livro(String titulo, String autor, String categoria, int numeroPaginas) {
		super(titulo, autor, categoria);
		this.numeroPaginas = numeroPaginas;
	}
	
	public int getNumeroPaginas() {
		return numeroPaginas;
	}
	
	public void setNumeroPaginas(int numeroPaginas) {
		this.numeroPaginas = numeroPaginas;
	}
	
	@Override
	public String toString() {
	    return super.toString() + 
	           String.format("%nNúmero de Páginas: %d", numeroPaginas);
	}

}
