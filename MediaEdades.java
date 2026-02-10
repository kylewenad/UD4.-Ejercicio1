//Calcular media de las edades
public class MediaEdades{
    
    public static int suma(int a, int b, int c, int d){
        int suma=(a+b+c+d);
    return suma;
    }
    
    public static int media (int suma, int numVariables){
        int media = suma/numVariables;
    return media;
    }
    
    public static void main(String args[]) {
        int edad1=98;
        int edad2=36;
        int edad3=35;
        int edad4=57;
        int numVariables=4;
        
        int resultadoSuma=suma(edad1, edad2, edad3, edad4);
        int resultadoMedia= media(resultadoSuma, numVariables);
        
        System.out.println("La media de las edades es de: "+ resultadoMedia+".");
    }
}