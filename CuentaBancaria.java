import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private Integer numeroCuenta;
    private Double saldo;

    public CuentaBancaria(String titular, Integer numeroCuenta, Double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void mostrarCuenta() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número de cuenta: " + this.numeroCuenta);
        System.out.println("Saldo: $" + this.saldo);
    }

    public void depositar(Double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
            System.out.println("Depósito exitoso: " + cantidad);
        } else {
            System.out.println("Cantidad inválida.");
        }
    }

    public void retirar(Double cantidad) {
        if (cantidad > 0 && this.saldo >= cantidad) {
            this.saldo -= cantidad;
            System.out.println("Retiro exitoso: " + cantidad);
        } else {
            System.out.println("No hay saldo suficiente.");
        }
    }

    public void transferir(CuentaBancaria destino, Double cantidad) {
        if (cantidad > 0 && this.saldo >= cantidad) {
            this.saldo -= cantidad;
            destino.depositar(cantidad);
            System.out.println("Transferencia exitosa: " + cantidad);
        } else {
            System.out.println("No se pudo realizar la transferencia.");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Cuenta 1");
        System.out.print("Titular: ");
        String titular1 = scan.nextLine();
        System.out.print("Número de cuenta: ");
        int num1 = scan.nextInt();
        System.out.print("Saldo inicial: ");
        double saldo1 = scan.nextDouble();

        CuentaBancaria cuenta1 = new CuentaBancaria(titular1, num1, saldo1);

        scan.nextLine();

        System.out.println("\n Cuenta 2");
        System.out.print("Titular: ");
        String titular2 = scan.nextLine();
        System.out.print("Número de cuenta: ");
        int num2 = scan.nextInt();
        System.out.print("Saldo inicial: ");
        double saldo2 = scan.nextDouble();

        CuentaBancaria cuenta2 = new CuentaBancaria(titular2, num2, saldo2);

        System.out.println("\n MENÚ ");
        System.out.println("1. Ver");
        System.out.println("2. Depositar");
        System.out.println("3. Retirar");
        System.out.println("4. Transferir");
        System.out.print("Seleccione una opción: ");
        int opcion = scan.nextInt();

        if (opcion == 1) {
            cuenta1.mostrarCuenta();
        } else if (opcion == 2) {
            System.out.print("Cantidad que desea depositar: ");
            double Scan = scan.nextDouble();
            cuenta1.depositar(Scan);
        } else if (opcion == 3) {
            System.out.print("Cantidad que desea retirar: ");
            double Scan = scan.nextDouble();
            cuenta1.retirar(Scan);
        } else if (opcion == 4) {
            System.out.print("Cantidad que desea transferir: ");
            double Scan = scan.nextDouble();
            cuenta1.transferir(cuenta2, Scan);
        } else {
            System.out.println("Opción inválida.");
        }

        System.out.println("\n Estado final ");
        System.out.println("Cuenta 1:");
        cuenta1.mostrarCuenta();
        System.out.println("Cuenta 2:");
        cuenta2.mostrarCuenta();

        scan.close();
    }
}