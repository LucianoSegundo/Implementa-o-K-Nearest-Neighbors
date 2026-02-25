package serviços;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import entidades.Lirios;
import entidades.gruposLirios;

public class OrganizarDados {

	private List<Lirios> lirio;

	public OrganizarDados() {
		lirio = new ArrayList<Lirios>();
	}

	public gruposLirios RetornarDados(int porcentagem) {

		this.lerArquivoLirio();

		return this.dividirBase(porcentagem);

	}

	private void lerArquivoLirio() {
		File dados = new File("./src/dados/iris.data");

		try (BufferedReader leitor = new BufferedReader(new FileReader(dados))) {

			String linha;
			int i = 1;
			while (true) {

				linha = leitor.readLine();

				if (linha != null && linha.isBlank() != true) {

					String[] da = linha.split(",");

					Double sepalL = Double.parseDouble(da[0]);
					Double sepalw = Double.parseDouble(da[1]);

					Double petalL = Double.parseDouble(da[2]);
					Double petalw = Double.parseDouble(da[3]);

					String calsse = da[4];

					Lirios li = new Lirios(sepalL, sepalw, petalL, petalw, calsse);

					this.lirio.add(li);
				} else
					break;

			}

			if (this.lirio.size() != 150)
				throw new Exception("A quantidade de item não é 150");

			leitor.close();

		} catch (Exception e) {
			System.out.println("Erro ao ler o arquivo");
			System.out.println(e.getMessage());
		}

	}

	private gruposLirios dividirBase(int porcentagem) {

		int total = lirio.size();
		int quantidade = (total * porcentagem) / 100;
		int terco = quantidade / 3;

		List<Lirios> teste = new ArrayList<>();

		List<Lirios> vi = new ArrayList<>();
		List<Lirios> ve = new ArrayList<>();
		List<Lirios> se = new ArrayList<>();

		Random random = new Random();
		for (int i = 0; i < quantidade; i++) {

			int numero = random.nextInt(total);

			total = total - 1;

			Lirios li = lirio.get(numero);

			if (li.getCalsse().equals("Iris-virginica") && vi.size() < terco) {

				vi.add(li);
				lirio.remove(numero);
			}
			else if (li.getCalsse().equals("Iris-versicolor") && ve.size() < terco) {

				ve.add(li);
				lirio.remove(numero);
			}
			else if (li.getCalsse().equals("Iris-setosa") && se.size() < terco) {

				se.add(li);
				lirio.remove(numero);
			} else i--;	
			
			if(vi.size() == terco && ve.size() == terco && se.size() == terco) {
				teste.addAll(se);
				teste.addAll(vi);
				teste.addAll(ve);
				break;
			}

		}

		return new gruposLirios(teste, lirio);

	}
}
