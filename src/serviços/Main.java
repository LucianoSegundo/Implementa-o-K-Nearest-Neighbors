package serviços;

import java.util.List;

import entidades.Lirios;

public class Main {

	public static void main(String[] args) {

		Knn novo = new Knn(30);

		int virTrue = 0;
		int verTrue = 0;
		int seTrue = 0;

		int virFalse = 0;
		int verFalse = 0;
		int seFalse = 0;

		int vir = 0;
		int ver = 0;
		int se = 0;

		List<Lirios> teste = novo.retornarTestes();

		for (Lirios lirios : teste) {

			String item = novo.testar(lirios, 1, 5);

			if (lirios.getCalsse().equals("Iris-virginica")) {
				vir++;
				System.out.println("Posicao: " + vir + " Esperado: " + lirios.getCalsse() + " Obtido: " + item + " Correto: " + lirios.getCalsse().equals(item));

				if (item.equals("Iris-virginica"))
					virTrue++;
				else
					virFalse++;
			} else if (lirios.getCalsse().equals("Iris-versicolor")) {
				ver++;
				System.out.println("Posicao: " + ver + " Esperado: " + lirios.getCalsse() + " Obtido: " + item + " Correto: " + lirios.getCalsse().equals(item));

				if (item.equals("Iris-versicolor"))
					verTrue++;
				else
					verFalse++;
			} else if (lirios.getCalsse().equals("Iris-setosa")) {
				se++;
				System.out.println("Posicao: " + se + " Esperado: " + lirios.getCalsse() + " Obtido: " + item + " Correto: " + lirios.getCalsse().equals(item));

				if (item.equals("Iris-setosa"))
					seTrue++;
				else
					seFalse++;
			}
		}
		System.out.println("Tamanho da Base de Testes: " + teste.size());
		System.out.println();
		System.out.println("Iris-virginica");
		System.out.println("Acertos: " + virTrue);
		System.out.println("Erros: " + virFalse);
		System.out.println("Total: " + vir);

		System.out.println();
		System.out.println("Iris-versicolor");
		System.out.println("Acertos: " + verTrue);
		System.out.println("Erros: " + verFalse);
		System.out.println("Total: " + ver);

		System.out.println();
		System.out.println("Iris-setosa");
		System.out.println("Acertos: " + seTrue);
		System.out.println("Erros: " + seFalse);
		System.out.println("Total: " + se);

		System.out.println();

	}

}
