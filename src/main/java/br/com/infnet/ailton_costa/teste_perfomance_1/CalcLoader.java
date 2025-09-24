package br.com.infnet.ailton_costa.teste_perfomance_1;
import br.edu.infnet.ailton_costa.teste_perfomance.model.domain.*;

public class CalcLoader {

	public static void main(String[] args) {
		
		
		CalculadoraCientifica cc = new CalculadoraCientifica();
		
		double resultado = cc.add(10, 4);
		
		System.out.println("= " + resultado);
	}
}