package polimorfismo.Ejercicio_2;

public class Calculadora {

    // Suma de 2 enteros
    public int sumar(int a, int b) {
        return a + b;
    }

    // Suma de 3 enteros
    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Suma de 2 decimales
    public double sumar(double a, double b) {
        return a + b;
    }

    // Concatenacion de cadenas
    public String sumar(String a, String b) {
        return a + " " + b;
    }

    //Suma de un entero y un decimal
    public double sumar(int a, double b){
        return a + b;
    }

    //Array
    public int sumar(int[] numeros) {
        int sumaTotal = 0;
        for (int n : numeros) {
            sumaTotal += n;
        }
        return sumaTotal;
    }
}

