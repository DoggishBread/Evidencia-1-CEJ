import java.util.Scanner;

public class CajeroAutomatico {

    private static class CuentaBancaria {
        private double saldo;

        public CuentaBancaria(double saldoInicial) {
            this.saldo = saldoInicial;
        }

        public double getSaldo() {
            return saldo;
        }

        public void depositar(double cantidad) {
            if (cantidad > 0) {
                saldo += cantidad;
                System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
            } else {
                System.out.println("Error: La cantidad a depositar debe ser positiva.");
            }
        }

        public void retirar(double cantidad) {
            if (cantidad > 0 && cantidad <= saldo) {
                saldo -= cantidad;
                System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
            } else if (cantidad > saldo) {
                System.out.println("Error: Saldo insuficiente.");
            } else {
                System.out.println("Error: La cantidad a retirar debe ser positiva.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CuentaBancaria miCuenta = new CuentaBancaria(1000.0);
        int opcion;

        do {
            System.out.println("\n--- Menú de Cajero Automático ---");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar Dinero");
            System.out.println("3. Retirar Dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Por favor, ingrese un número del 1 al 4.");
                scanner.next();
                System.out.print("Seleccione una opción: ");
            }
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Su saldo actual es: $" + miCuenta.getSaldo());
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a depositar: $");
                    double deposito = scanner.nextDouble();
                    miCuenta.depositar(deposito);
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad a retirar: $");
                    double retiro = scanner.nextDouble();
                    miCuenta.retirar(retiro);
                    break;
                case 4:
                    System.out.println("Gracias por usar el cajero automático. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }
}