import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("¿El numero 8 es par?: " + Algoritmos.esPar(8));
        System.out.println("¿El numero 5 es par?: " + Algoritmos.esPar(5));
        System.out.println("¿El numero 3 es primo?: " + Algoritmos.esPrimo(3));
        System.out.println("¿El numero 10 es primo?: " + Algoritmos.esPrimo(10));

        System.out.println("String en reversa: ");
        System.out.println("palabra: " + Algoritmos.stringEnReversa("palabra"));
    
        System.out.println("¿Es palindromo?: ");
        System.out.println("hola: " + Algoritmos.esPalindromo("ola"));
        System.out.println("olo: " + Algoritmos.esPalindromo("olo"));

        System.out.println("Secuencia: ");
        Algoritmos.secuenciaFizzBuzz(15);
    } 
}