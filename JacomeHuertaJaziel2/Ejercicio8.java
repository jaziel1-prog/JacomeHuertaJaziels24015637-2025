public class Ejercicio8{
	public static void main(String args[]){
	double ahorro=0;
	double dinmensual=500;
	double interes=0.09;
	
	
	for(int i=1;i<=12;i++){
		ahorro+=dinmensual;
		ahorro+=ahorro*interes;
	System.out.println("Mes " + i + "; $ " + ahorro);
		}	
	System.out.println("El total ahorrado final es;" + "$" + ahorro);
	}
}