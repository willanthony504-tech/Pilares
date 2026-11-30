package polimorfismo.Ejercicio_3;

public class MainAreas {

    public static void main(String[] args) {
        Figura[] figuras = {
                new Cuadrado(4),
                new Circulo(3),
                new Triangulo(5, 6),
                new Rectangulo(5, 6),
                new Rectangulo(6, 7)
        };

        double areaTotal = 0;

        for (Figura f : figuras) {
            double area = f.calcularArea();
            System.out.println("Area parcial: " + area);
            areaTotal += area;
        }

        System.out.println("AREA TOTAL: " + areaTotal);
        System.out.println("------------");

        // AQUÍ DEBEN IR LAS LÍNEAS (antes de cerrar el main):
        Figura figuraGanadora = encontrarMayorArea(figuras);

        if (figuraGanadora != null) {
            System.out.println("------------------------------------");
            System.out.println("FIGURA CON MAYOR ÁREA:");
            System.out.println(" - Figura: " + figuraGanadora.getClass().getSimpleName());
            System.out.println(" - Área: "  + figuraGanadora.calcularArea());
        }

    } // Fin del main

    // Metodo del reto extra fuera del main pero dentro de la clase
    public static Figura encontrarMayorArea(Figura[] figuras) {
        if (figuras == null || figuras.length == 0) return null;

        Figura mayor = figuras[0];
        for (Figura f : figuras) {
            if (f.calcularArea() > mayor.calcularArea()) {
                mayor = f;
            }
        }
        return mayor;
    }
}