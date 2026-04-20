import java.util.Scanner;

public class Sistema {
    private Scanner sc;

    public Sistema(){
        sc = new Scanner(System.in);
    }


    public static int menu(){
        Scanner sc = new Scanner(System.in);
        int opc;
        System.out.println("SELECCIONE UNA OPCCION");
        System.out.println("1.Ingresar informacion");
        System.out.println("2.Depositar Dinero");
        System.out.println("3.Retirar Dinero");
        System.out.println("4.Revisar el interes anual");
        System.out.println("5.Revisar informacion de la cuenta");
        System.out.println("6.Salir");
        System.out.print(">>");
        opc = sc.nextInt();
        return opc;
    }
    public CuentaBancaria PruebaBancaria(){
        System.out.println("INGRESE LOS SIGUIENTES DATOS:");
        System.out.print("Titular:");
        String nombre = sc.next();
        System.out.print("Numero de cuenta:");
        String numeroCuenta = sc.next();
        System.out.print("Saldo Actual:");
        double saldoActual = sc.nextDouble();
        CuentaBancaria cb = new CuentaBancaria(nombre,numeroCuenta,saldoActual);
        return  cb;
    }

    public void depositarDinero(CuentaBancaria cuentaBancaria){
        System.out.print("Ingrese la cantidad a depositar:");
        double monto = sc.nextDouble();
        cuentaBancaria.depositar(monto);
        System.out.println("El saldo actualizado es:"+cuentaBancaria.getSaldoActual());
    }

    public void retirarDinero(CuentaBancaria cuentaBancaria){
        System.out.print("Ingrese la cantidad a retirar:");
        double retiro = sc.nextDouble();
        cuentaBancaria.retirar(retiro);
        System.out.println("El saldo actualizado es:"+cuentaBancaria.getSaldoActual());
    }

    public void interesAnual(CuentaBancaria cuentaBancaria){
        double SaldoInteres = cuentaBancaria.calcularInteresAnual(0.05);
        System.out.println("El interes anual fue:"+SaldoInteres);
    }

    public void mostrarCuenta(CuentaBancaria cuentaBancaria){
        System.out.println(cuentaBancaria);
    }
}
