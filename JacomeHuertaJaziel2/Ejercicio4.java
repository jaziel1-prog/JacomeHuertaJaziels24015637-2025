import java.util.Scanner;
	public class Ejercicio4{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double saldo=5000.00;
	double retiro;
	char continuar;
	do{
	System.out.println("===Bienvenido===");
	System.out.println("Tu saldo disponible es de:" + saldo);
	System.out.println("¿Cuánto deseas retirar?");
	retiro=sc.nextDouble();
	if(saldo>=retiro){
	saldo-=retiro;
	System.out.println("Tu saldo es de:" + saldo);
	}else{
	System.out.println("Saldo insuficiente");
	}
	System.out.println("¿Deseas realizar más operaciones?(s/n)");
	continuar=sc.next().charAt(0);
	}while(continuar=='s'||continuar=='S');
	System.out.println("Hasta pronto");
	sc.close();
	}
}