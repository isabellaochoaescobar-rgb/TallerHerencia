package model;

public class CuentaCorriente extends Cuenta{
    private float  sobregiro;

    public CuentaCorriente(float saldo, float tasaAnual, int sobregiro) {
        super(saldo, tasaAnual);
        this.sobregiro = sobregiro;
    }

    public float getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(float sobregiro) {
        this.sobregiro = sobregiro;
    }

    @Override
    public void consignarDinero(float dinero) {
        if(getSobregiro()!=0){
            if(dinero>getSobregiro()){
                dinero = dinero - getSobregiro();
                setSobregiro(0);
                setSaldo(saldo + dinero);
            }else{
                setSobregiro(sobregiro -dinero);
            }
        }
    }

    @Override
    public void retirarDinero(float cantRetirar) {
        if(cantRetirar>0) {
            if(cantRetirar>getSaldo()){
                setSobregiro (cantRetirar - saldo);
                setSaldo(0);
            }else{
                setSaldo(saldo - cantRetirar);
            }
            setnRetiros(nRetiros++);
            System.out.println("El retiro fue exitoso");
        } else{
            System.out.println("No es posible retirar un valor menor a 0.");
        }
    }

    @Override
    public void extractoMensual() {
        setSaldo (saldo - comisionMensual);
        interesMensual(getSaldo());
    }


    public void imprimir() {
        System.out.println("CuentaCorriente{" +
                "sobregiro=" + sobregiro +
                ", saldo=" + saldo +
                ", comisionMensual=" + comisionMensual + ", transacciones=" + (nRetiros + nConsugnaciones) +
                '}');
    }
}
