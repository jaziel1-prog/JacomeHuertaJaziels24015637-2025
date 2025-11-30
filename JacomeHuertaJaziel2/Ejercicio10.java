import java.util.Scanner;
	public class Ejercicio10{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int num[]= new int[10];
		for(int i=0;i<num.length;i++){
		System.out.println("Introduce un número");
		num[i]=sc.nextInt();
		}
	System.out.println("Números en orden inverso: ");
	for(int i=num.length-1;i>=0;i--){
	System.out.println(num [i]);
		}
	}
}