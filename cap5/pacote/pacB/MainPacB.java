package pacB;
import pacA.Calculadora; 
public class MainPacB extends Calculadora{
	void main(){
	  Calculadora c= new Calculadora();
	  MainPacB m= new MainPacB();
	  //c.multiplicar(5,4);
	  //c.dividir(20,4);
	  //c.subtrair(20,4);
	  m.subtrair(20,4);
	  m.somar(30,40);
	}
}
