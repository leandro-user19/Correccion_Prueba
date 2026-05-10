public class DronCarga extends Dron{
    private double costoPorKg;

    public DronCarga(){

        super();

        setCodigo("CAR001");
        setModelo("CargaMax");
        setDistanciaKm(45);
        setPesoPaquete(20);
        setHorasVuelo(4);

        this.costoBase = 6;
    }


    @Override
    public double calcularCostoEntrega() {
        return costoBase+(45*0.50)+(20*5);
    }

    @Override
    public boolean validarDatos() {
        if (getPesoPaquete()>=30 || getHorasVuelo()>=5){
            return false;
        }else{
            return true;
        }
    }


    public double getCostoPorKg() {
        return costoPorKg;
    }

    public void setCostoPorKg(double costoPorKg) {
        this.costoPorKg = costoPorKg;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("codigo: " + getCodigo());
        System.out.println("modelo: " + getModelo());
        System.out.println("distancia: " + getDistanciaKm());
        System.out.println("peso del paquete: " + getPesoPaquete());
        System.out.println("Horas vuelo: " + getHorasVuelo());

        System.out.println("Costo Base: " + costoBase);

        System.out.println("Costo de entrega: "
                + calcularCostoEntrega());
    }
}


