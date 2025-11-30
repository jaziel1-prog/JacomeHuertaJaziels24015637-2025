import java.util.Scanner;
	public class Ejercicio12{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double montos[]=new double[7];
	for(int i=0;i<7;i++){
	System.out.println("Ingrese el monto" + (i+1) + ": ");
		montos[i]=sc.nextDouble();
		}
	double total=0;
	for(double v : montos){
		total+=v;
	}
	double mayor=montos[0];
	int diaMayor=1;
	for(int i=1; i<7;i++){
		if(montos[i]>mayor){
		mayor=montos[i];
		diaMayor=i+1;
		}
	}
	System.out.println("Las ventas totales de la semana son: " + total);
	System.out.println("El día con mayores ventas es el  día" +  diaMayor + "con una venta de: " + mayor);
	}
}