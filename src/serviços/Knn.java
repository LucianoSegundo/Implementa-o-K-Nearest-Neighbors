package serviços;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import entidades.EntidadeProximidade;
import entidades.Lirios;
import entidades.gruposLirios;

public class Knn {

	private gruposLirios grupo;

	public Knn(int poncentagem) {

		this.grupo = new OrganizarDados().RetornarDados(poncentagem);
	}

	public List<Lirios> retornarTestes() {

		return grupo.teste;

	}

	public void testar(Lirios vitima, int tipo) {

		System.out.println("Total de 150 especimes, foram usadas no treinamento: " + grupo.treino.size());
		System.out.println("Reservados para teste foram: " + grupo.teste.size());
		System.out.println();

		System.out.println(" O classificação esperada para a vitima é: " + vitima.getCalsse());
		System.out.println();
		List<EntidadeProximidade> resultado = gerarTabela(vitima, 2);

		System.out.println(" O classificação Obtida para vitima foi: " + resultado.get(0).calsse());
		System.out.println();
		System.out.println("classificação final");
		System.out.println();

		for (int i = 0; i < resultado.size(); i++) {
			System.out.println("Posicao: " + i + " ; Proximidade: " + resultado.get(i).proximidade() + " ; Classe :"
					+ resultado.get(i).calsse());
		}

	}

	private List<EntidadeProximidade> gerarTabela(Lirios novo, int tipo) {

		List<EntidadeProximidade> entidades = new ArrayList<EntidadeProximidade>();

		for (Lirios li : grupo.treino) {
			EntidadeProximidade ep = null;

			if (tipo == 1)
				ep = new EntidadeProximidade(li.getCalsse(), Euclides(li, novo));
			else if (tipo == 2)
				ep = new EntidadeProximidade(li.getCalsse(), manratam(li, novo));
			else
				ep = new EntidadeProximidade(li.getCalsse(), Minkowski(li, novo, tipo));

			entidades.add(ep);

		}

		entidades.sort(Comparator.comparing(EntidadeProximidade::proximidade));

		return entidades;
	}

	private Double Euclides(Lirios alvo, Lirios novo) {

		Double x1 = (alvo.getPetalLen() - novo.getPetalLen());
		Double x2 = (alvo.getPetalWid() - novo.getPetalWid());
		Double x3 = (alvo.getSepalLen() - novo.getSepalLen());
		Double x4 = (alvo.getSepalWId() - novo.getSepalWId());

		if (x1 < 0)
			x1 = x1 * -1;
		if (x2 < 0)
			x2 = x2 * -1;
		if (x3 < 0)
			x3 = x3 * -1;
		if (x4 < 0)
			x4 = x4 * -1;

		Double elevacao = Math.pow(x1, 2) + Math.pow(x2, 2) + Math.pow(x3, 2) + Math.pow(x4, 2);

		return Math.sqrt(elevacao);

	}

	private Double Minkowski(Lirios alvo, Lirios novo, int elevacao) {

		Double x1 = (alvo.getPetalLen() - novo.getPetalLen());
		Double x2 = (alvo.getPetalWid() - novo.getPetalWid());
		Double x3 = (alvo.getSepalLen() - novo.getSepalLen());
		Double x4 = (alvo.getSepalWId() - novo.getSepalWId());

		if (x1 < 0)
			x1 = x1 * -1;
		if (x2 < 0)
			x2 = x2 * -1;
		if (x3 < 0)
			x3 = x3 * -1;
		if (x4 < 0)
			x4 = x4 * -1;

		Double preResultado = Math.pow(x1, elevacao) + Math.pow(x2, elevacao) + Math.pow(x3, elevacao)
				+ Math.pow(x4, elevacao);

		return Math.pow(preResultado, 10 / elevacao);

	}

	private Double manratam(Lirios alvo, Lirios novo) {

		Double x1 = (alvo.getPetalLen() - novo.getPetalLen());
		Double x2 = (alvo.getPetalWid() - novo.getPetalWid());
		Double x3 = (alvo.getSepalLen() - novo.getSepalLen());
		Double x4 = (alvo.getSepalWId() - novo.getSepalWId());

		if (x1 < 0)
			x1 = x1 * -1;
		if (x2 < 0)
			x2 = x2 * -1;
		if (x3 < 0)
			x3 = x3 * -1;
		if (x4 < 0)
			x4 = x4 * -1;

		return (x1 + x2 + x3 + x4);

	}

}
