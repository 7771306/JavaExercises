import java.util.Scanner;

public class Clase {
    public static void main(String[] args) {
        // Crear el objeto Scanner para leer datos del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar los tres números enteros
        System.out.print("Ingresa el primer número entero: ");
        int numero1 = scanner.nextInt();

        System.out.print("Ingresa el segundo número entero: ");
        int numero2 = scanner.nextInt();

        System.out.print("Ingresa el tercer número entero: ");
        int numero3 = scanner.nextInt();

        // Calcular la suma
        int suma = numero1 + numero2 + numero3;

        // Calcular el promedio (usando double para obtener decimales)
        double promedio = suma / 3.0;

        // Determinar el número mayor usando condicionales
        int mayor;
        if (numero1 >= numero2 && numero1 >= numero3) {
            mayor = numero1;
        } else if (numero2 >= numero1 && numero2 >= numero3) {
            mayor = numero2;
        } else {
            mayor = numero3;
        }

        // Mostrar los resultados por consola
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Números ingresados: " + numero1 + ", " + numero2 + ", " + numero3);
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Número mayor: " + mayor);

        // Cerrar el scanner para liberar recursos
        scanner.close();
    }
}
