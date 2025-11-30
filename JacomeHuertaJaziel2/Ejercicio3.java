import java.util.Scanner;
	public class Ejercicio3{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int opc;
	char continuar;
	do{
	System.out.println("===Bienvenido al cajero de CFE===");
	System.out.println("Mostrando menú");
	System.out.println("1.- Consulta.");
	System.out.println("2.- Pago del mes.");
	System.out.println("3.- Pago de adeudo.");
	System.out.println("4.- Salir.");
	opc=sc.nextInt();

	switch(opc){
	
	case 1:
		System.out.println("Tiene un adeuado de $1000.00");
		break;
	case 2:
		System.out.println("El pago del mes es de $1000.00");
		break;
	case 3:
		System.out.println("El pago a caducado, su adeudo es de $1000.00");
		break;
	case 4:	
		System.out.println("Salir");
	default:
		System.out.println("Ingresa un número del 1 al 4");
		}	
	System.out.println("¿Desea continuar con otro servicio?(s/n:)");
	continuar=sc.next().charAt(0);
	}while(continuar=='s'||continuar=='S');
	System.out.println("Hasta luego. Tenga un bonito dia");
	sc.close();
	}
}