package model;

public class CuentaAhorros extends Cuenta {
    private boolean estaActiva;

    public CuentaAhorros(float saldo, float tasaAnual, boolean estaActiva) {
        super(saldo, tasaAnual);
        this.estaActiva = true;
    }

    public boolean activa(){
        if(getSaldo()<10000){
            estaActiva = false;
        }
        return estaActiva;
    }

    public boolean isEstaActiva() {
        return estaActiva;
    }

    public void setEstaActiva(boolean estaActiva) {
        this.estaActiva = estaActiva;
    }


    @Override
    public void consignarDinero(float dinero) {
        if (dinero > 0 && estaActiva) {
            setSaldo (saldo + dinero);
            nConsugnaciones++;
            System.out.println("Consignación exitosa.");
        }else{
            System.out.println("La consignacion fallo. La cuenta esta inactiva o ha ingresado un numero menor a 0.");
        }
    }

    @Override
    public void retirarDinero(float cantRetirar) {
        if(estaActiva) {
            if (cantRetirar < saldo) {
                setSaldo(saldo - cantRetirar);
                nRetiros++;
                System.out.println("El retiro fue exitoso");
            } else {
                System.out.println("El retiro no se efectuo. La cantidad a retirar es mayor al saldo de la cuenta. ");
            }
        }else{
            System.out.println("No se puede realizar el retiro, la cuenta esta inactiva");
        }

    }

    @Override
    public void extractoMensual() {
        setSaldo (saldo - comisionMensual);
        interesMensual(getSaldo());
        if (getnRetiros() > 4) {
            acumularComision(1000);
        }

        if(!estaActiva){
            System.out.println ("La cuenta se encuentra inactiva");
        }
    }

    public void imprimir() {
        System.out.println("CuentaCorriente{" +
                ", saldo=" + saldo +
                ", comisionMensual=" + comisionMensual + ", transacciones=" + (nRetiros + nConsugnaciones) +
                '}');
    }
}
