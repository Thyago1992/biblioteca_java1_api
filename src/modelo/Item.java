package modelo;

public abstract class Item {
	
	private String titulo;
	private String autor;
	private String categoria;
	
	public Item(String titulo, String autor, String categoria) {
		this.titulo = titulo;
		this.autor = autor;
		this.categoria = categoria;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	
	@Override
	public String toString() {
	    return String.format("Título: %s%nAutor: %s%nCategoria: %s",
	        titulo, autor, categoria);
	}
	
	

}




