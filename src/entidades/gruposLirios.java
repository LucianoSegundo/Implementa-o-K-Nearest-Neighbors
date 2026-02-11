package entidades;

import java.util.ArrayList;
import java.util.List;

public class gruposLirios {

	public List<Lirios> teste = new ArrayList<Lirios>();
	
	public List<Lirios> treino = new ArrayList<Lirios>();

	public gruposLirios() {
		
		this.teste = new ArrayList<Lirios>();
		
		this.treino = new ArrayList<Lirios>();
	}

	public gruposLirios(List<Lirios> teste, List<Lirios> treino) {
		super();
		this.teste = teste;
		this.treino = treino;
	}
	
}
