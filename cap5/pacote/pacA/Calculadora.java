package pacA;
public class Calculadora{

	private void multiplicar(int n1, int n2){
	  IO.println(n1*n2);
	}
	void dividir(int n1, int n2){
	  IO.println(n1/n2);
	}
	protected void subtrair(int n1, int n2){
	  IO.println(n1-n2);
	}
	public void somar(int n1, int n2){
	  IO.println(n1+n2);
	}
	void main(){
	  multiplicar(12,4);
	  dividir(12,4);
	  subtrair(12,4);
	  somar(12,4);
	  
	}
}
