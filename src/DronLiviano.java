public class DronLiviano extends Dron{
    private double limiteHoras=2;
    private double limitepeso=5;

    public DronLiviano(){

        super();

        setCodigo("LIV001");
        setModelo("LivianoX");
        setDistanciaKm(12.5);
        setPesoPaquete(2.3);
        setHorasVuelo(1.5);

        this.costoBase = 3;

        this.limiteHoras = 2;
        this.limitepeso = 5;
    }

    @Override
    public double calcularCostoEntrega() {
        return costoBase+(12.5*0.50);
    }

    @Override
    public boolean validarDatos() {
        if (getPesoPaquete()>=5 || getHorasVuelo()>=2){
            return false;
        }else{
            return true;
        }
    }

    public double getLimiteHoras() {
        return limiteHoras;
    }

    public void setLimiteHoras(double limiteHoras) {
        this.limiteHoras = limiteHoras;
    }


    public double getLimitepeso() {
        return limitepeso;
    }

    public void setLimitepeso(double limitepeso) {
        this.limitepeso = limitepeso;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("codigo: " + getCodigo());
        System.out.println("modelo: " + getModelo());
        System.out.println("distancia: " + getDistanciaKm());
        System.out.println("peso del paquete: " + getPesoPaquete());
        System.out.println("Horas vuelo: " + getHorasVuelo());

        System.out.println("Limite de horas: " + limiteHoras);
        System.out.println("Limite de peso: " + limitepeso);

        System.out.println("Costo Base: " + costoBase);

        System.out.println("Costo de entrega: "
                + calcularCostoEntrega());
    }
}
