package app;

import model.CuentaAhorros;

public class Applicacion {
    public static void main(String[] args) {
        CuentaAhorros miCuenta = new CuentaAhorros(15000f, 0.12f, true);

        System.out.println("Estado inicial de la cuenta:");
        miCuenta.toString();

        // Hacemos algunas consignaciones
        miCuenta.consignarDinero(5000f);
        miCuenta.consignarDinero(3000f);

        // Hacemos algunos retiros
        miCuenta.retirarDinero(2000f);
        miCuenta.retirarDinero(1000f);
        miCuenta.retirarDinero(500f);
        miCuenta.retirarDinero(500f);
        miCuenta.retirarDinero(1000f);

        miCuenta.extractoMensual();



        System.out.println("\nEstado actualizado");
        miCuenta.imprimir();
    }
}
