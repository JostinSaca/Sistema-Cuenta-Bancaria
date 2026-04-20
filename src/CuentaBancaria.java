public class CuentaBancaria {

    private String nombre;
    private String numeroCuenta;
    private double saldoActual;

    public CuentaBancaria(String nombre, String numeroCuenta, double saldoActual) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        setSaldoActual(saldoActual);
    }

    public CuentaBancaria(String nombre, String numeroCuenta) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        saldoActual = 0.0;
    }

    public CuentaBancaria(){

    }


    public void depositar(double cantidadDinero){
        if (cantidadDinero>0){
            saldoActual += cantidadDinero;
        }

    }

    public boolean retirar(double cantidadDinero){

        if (cantidadDinero>0 && cantidadDinero<= saldoActual){
            saldoActual -=cantidadDinero;
            return true;
        }
        return false;

    }

    public double calcularInteresAnual(double tasa){

        double saldoFinal = saldoActual*Math.pow(1+tasa,1);
        return saldoFinal;
    }

    @Override
    public String toString(){
        return "titular:"+nombre+
                "\nnumero de cuenta:"+numeroCuenta+
                "\nsaldo:"+saldoActual;

    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(double saldoActual) {
        if (saldoActual >= 0) {
            this.saldoActual = saldoActual;
        }else{
            this.saldoActual = 0.0;
        }
    }
}
