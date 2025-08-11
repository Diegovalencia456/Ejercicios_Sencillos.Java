import java.util.Scanner;

public class NumerosPrimos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un número: ");
        
        
        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();

            if (numero < 2) {
                System.out.println("No es primo");
            } else {
                boolean esPrimo = true;
                for (int i = 2; i <= Math.sqrt(numero); i++) {
                    if (numero % i == 0) {
                        esPrimo = false;
                        break;
                    }
                }

                if (esPrimo) {
                    System.out.println("Es primo");
                } else {
                    System.out.println("No es primo");
                }
            }
        } else {
            System.out.println("Error. Por favor ingresa un número entero.");
        }

        scanner.close();
    }
}