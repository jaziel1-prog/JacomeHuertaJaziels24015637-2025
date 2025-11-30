import java.util.Scanner;
	public class Ejercicio1{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	String nombre="";
	
	while(!nombre.equals("Fin")){
	System.out.println("Escribe el nombre");
	nombre=sc.next();
		}
	sc.close();
	}	
}