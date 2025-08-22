package projeto_poo;

public class objetos_Animais {
	public static void main(String[] args) {

		Animal vaca = new Animal();
		vaca.setNome("Mimosa");
		vaca.setEspecie("Bovina");
		vaca.setCor("Branca e preta");
		vaca.setSom("Muu");

		System.out.println("--- Vaca ---");
		System.out.println("Nome: " + vaca.getNome());
		System.out.println("Espécie: " + vaca.getEspecie());
		System.out.println("Cor: " + vaca.getCor());
		System.out.println("Som: " + vaca.getSom());
		System.out.println();

		Animal bezerro = new Animal();
		bezerro.setNome("Boiadeiro");
		bezerro.setEspecie("Bovina");
		bezerro.setCor("Marrom");
		bezerro.setSom("Muuu");

		System.out.println("--- Bezerro ---");
		System.out.println("Nome: " + bezerro.getNome());
		System.out.println("Espécie: " + bezerro.getEspecie());
		System.out.println("Cor: " + bezerro.getCor());
		System.out.println("Som: " + bezerro.getSom());
		System.out.println();

		Animal cabrito = new Animal();
		cabrito.setNome("Caprino");
		cabrito.setEspecie("Caprino");
		cabrito.setCor("Preto");
		cabrito.setSom("Beeee");

		System.out.println("--- Cabrito ---");
		System.out.println("Nome: " + cabrito.getNome());
		System.out.println("Espécie: " + cabrito.getEspecie());
		System.out.println("Cor: " + cabrito.getCor());
		System.out.println("Som: " + cabrito.getSom());
		System.out.println();

		Animal cachorro = new Animal();
		cachorro.setNome("Bob");
		cachorro.setEspecie("Canina");
		cachorro.setCor("Caramelo");
		cachorro.setSom("Au au");

		System.out.println("--- Cachorro ---");
		System.out.println("Nome: " + cachorro.getNome());
		System.out.println("Espécie: " + cachorro.getEspecie());
		System.out.println("Cor: " + cachorro.getCor());
		System.out.println("Som: " + cachorro.getSom());
		System.out.println();

		Animal galinha = new Animal();
		galinha.setNome("Luna");
		galinha.setEspecie("Ave");
		galinha.setCor("Vermelha e branca");
		galinha.setSom("Cocoricó");

		System.out.println("--- Galinha ---");
		System.out.println("Nome: " + galinha.getNome());
		System.out.println("Espécie: " + galinha.getEspecie());
		System.out.println("Cor: " + galinha.getCor());
		System.out.println("Som: " + galinha.getSom());
	}
}
