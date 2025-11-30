import java.util.Scanner;
 	public class Ejercicio9{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double[] calif=new double[6];
	double suma=0;
		for(int i=0;i<calif.length;i++){
		System.out.println("Ingrese la calificación de lo estudiantes");
		calif[i]=sc.nextDouble();
		suma+=calif[i];
		}
	double prom=suma/calif.length;
	System.out.println("Calificaciones ingresadas: ");
	for(int i=0;i<calif.length;i++){
	System.out.println("Estudiante " + (i+1) + ": " + calif[i]);
	}
	System.out.println("El promedio general del grupo es: " + prom);
	}
}