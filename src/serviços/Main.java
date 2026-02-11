package serviços;

import java.util.List;
import java.util.Random;

import entidades.Lirios;

public class Main {

	public static void main(String[] args) {

		Knn novo = new Knn(20);

		List<Lirios> teste = novo.retornarTestes();

		Random random = new Random();

		int numero = random.nextInt(teste.size());

		System.out.println(
				"De um total de " + teste.size() + " amostras, foi selecionada a amostra " + numero + " para o teste.");
		System.out.println();
		System.out.println(
				"Foi escolhido um numero entre 1 e 9, onde 1 significa que será usada a distancia de Euclides, 2 que será usada a distancia de manrathan e 3 ou mais que será usada a outra distancia que usa numeros exponenciais maiores que 2, sendo que o número sorteado será a potencia da operação.");
		int numero2 = random.nextInt(9) +1;
		System.out.println("O valor sorteado foi: " + numero2);

		System.out.println();
		
		novo.testar(teste.get(numero), numero2);

	}

}
