package projeto_poo;

public class objeto_Aviao {

	String modelo;
	String companhia;
	String cor;
	String ano;

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getModelo() {
		return modelo;
	}

	public void setCompanhia(String companhia) {
		this.companhia = companhia;
	}

	public String getCompanhia() {
		return companhia;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getCor() {
		return cor;
	}

	public void setAno(String ano) {
		this.ano = ano;
	}

	public String getAno() {
		return ano;
	}

	public String decolar() {
		return "o avião está decolando";
	}

	public String voar() {
		return "o avião está voando";
	}

	public String pousar() {
		return "o avião está pousando";
	}

	public String comunicacao() {
		return " o avião está comuniucando com a base";

	}

}
