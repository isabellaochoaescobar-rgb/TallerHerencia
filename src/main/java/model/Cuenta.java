package model;

public abstract class Cuenta {
    protected float saldo;
    protected int nConsugnaciones;
    protected int nRetiros;
    protected float tasaAnual;
    protected float comisionMensual;

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.nConsugnaciones = 0;
        this.nRetiros = 0;
        this.tasaAnual = tasaAnual;
        this.comisionMensual = 0;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public int getnConsugnaciones() {
        return nConsugnaciones;
    }

    public void setnConsugnaciones(int nConsugnaciones) {
        this.nConsugnaciones = nConsugnaciones;
    }

    public int getnRetiros() {
        return nRetiros;
    }

    public void setnRetiros(int nRetiros) {
        this.nRetiros = nRetiros;
    }

    public float getTasaAnual() {
        return tasaAnual;
    }

    public void setTasaAnual(float tasaAnual) {
        this.tasaAnual = tasaAnual;
    }

    public float getComisionMensual() {
        return comisionMensual;
    }

    public void setComisionMensual(float comisioneAnual) {
        this.comisionMensual = comisionMensual;
    }

    public void acumularComision (float nuevaComision){
        setComisionMensual (comisionMensual + nuevaComision);
    }

    //METODOS

    /**
     * Metodo que permite consignar y actualizar el saldo
     */
    public abstract void consignarDinero (float dinero);

    /**
     * Metodo para retirar dinero de la cuenta
     */
    public abstract void retirarDinero(float cantRetirar);

    /**
     * Metodo que permite calcular el intereses mensual
     */
    public  void interesMensual(float nuevoSaldo){
        float tasaMensual = (tasaAnual / 12) / 100;
        float interes = saldo*tasaMensual;
        saldo += interes;
    }

    /**
     * Metodo para el extracto mensual
     */
    public abstract void extractoMensual();

    @Override
    public String toString() {
        return "Cuenta{" +
                "saldo=" + saldo +
                ", nConsugnaciones=" + nConsugnaciones +
                ", nRetiros=" + nRetiros +
                ", tasaAnual=" + tasaAnual +
                ", comisionMensual=" + comisionMensual +
                '}';
    }
}

