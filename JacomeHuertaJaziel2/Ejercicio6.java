import java.util.Scanner;
	public class Ejercicio6{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int apro=0, repro=0;
	double sum=0,calif;
	for(int i=1;i<=5;i++){
	System.out.println("Ingresa las calificaciones de los alumnos");
	System.out.println("Calificación del alumno " + i + ": ");
	calif=sc.nextInt();
		if(calif>5){
		apro++;
		}
		else{
		repro++;
		}
	sum+=calif;
	}
	double prom=sum/5;
	System.out.println("Número total de aprobados: " + apro);
	System.out.println("Número total de reprobados: " +  repro);
	}
}