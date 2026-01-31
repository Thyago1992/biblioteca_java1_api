package modelo;

public class Revista extends Item {

	int numeroEdicao;

	public Revista(String titulo, String autor, String categoria, int numeroEdicao) {
		super(titulo, autor, categoria);
		this.numeroEdicao = numeroEdicao;
	}

	public int getNumeroEdicao() {
		return numeroEdicao;
	}

	public void setNumeroEdicao(int numeroEdicao) {
		this.numeroEdicao = numeroEdicao;
	}
	
	@Override
	public String toString() {
	    return super.toString() + 
	           String.format("%n%dª Edição", numeroEdicao);
	}

}
