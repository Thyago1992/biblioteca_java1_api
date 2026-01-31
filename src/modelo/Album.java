package modelo;

public class Album extends Item {

	private int numeroFaixas;

	public Album(String titulo, String autor, String categoria, int numeroFaixas) {
		super(titulo, autor, categoria);
		this.numeroFaixas = numeroFaixas;
	}

	public int getNumeroFaixas() {
		return numeroFaixas;
	}

	public void setNumeroFaixas(int numeroFaixas) {
		this.numeroFaixas = numeroFaixas;
	}
	
	@Override
	public String toString() {
	    return super.toString() + 
	           String.format("%nNúmero de Faixas: %d", numeroFaixas);
	}


}
