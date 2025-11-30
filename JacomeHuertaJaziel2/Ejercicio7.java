import java.util.Scanner;
	class Ejercicio7{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int num;
	System.out.println("Introduce un número");
	num=sc.nextInt();
	System.out.println("La tabla de:" + num);
	
	for(int i=1;i<=10;i++){
	System.out.println(num + "*" + i + "=" + num*i);
		}
	}
}