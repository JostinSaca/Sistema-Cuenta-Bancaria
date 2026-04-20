//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Sistema sis = new Sistema();

    CuentaBancaria cb1 = new CuentaBancaria();
    int opc;

    do {

        opc = Sistema.menu();
        switch (opc){

            case 1:
                cb1 =sis.PruebaBancaria();
                break;
            case 2:
                sis.depositarDinero(cb1);
                break;
            case 3:
                sis.retirarDinero(cb1);
                break;
            case 4:
                sis.interesAnual(cb1);
                break;
            case 5:
                sis.mostrarCuenta(cb1);
                break;
            case 6:
                break;

        }

    }while (opc != 6);

}
