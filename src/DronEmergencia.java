public class DronEmergencia extends Dron{
    private double recargoUrgencia;
    private int nivelPrioridad;

    public DronEmergencia(){

        super();

        setCodigo("EMG001");
        setModelo("Emergente");
        setDistanciaKm(8);
        setPesoPaquete(3);
        setHorasVuelo(1);

        this.costoBase = 8;

        this.recargoUrgencia = 10;
        this.nivelPrioridad = 2;
    }


    public double getRecargoUrgencia() {
        return recargoUrgencia;
    }

    public void setRecargoUrgencia(double recargoUrgencia) {
        this.recargoUrgencia = recargoUrgencia;
    }

    public int getNivelPrioridad() {
        return nivelPrioridad;
    }

    public void setNivelPrioridad(int nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }

    @Override
    public double calcularCostoEntrega() {
        return getCostoBase()+(getDistanciaKm()*1)+recargoUrgencia;
    }

    @Override
    public boolean validarDatos() {
        if (getPesoPaquete()>=10 || getHorasVuelo()>=3 || (nivelPrioridad<1||nivelPrioridad>3)){
            return false;
        }else{
            return true;
        }

    }

    @Override
    public void mostrarInformacion() {

        System.out.println("codigo: " + getCodigo());
        System.out.println("modelo: " + getModelo());
        System.out.println("distancia: " + getDistanciaKm());
        System.out.println("peso del paquete: " + getPesoPaquete());
        System.out.println("Horas vuelo: " + getHorasVuelo());

        System.out.println("Costo Base: " + costoBase);

        System.out.println("Recargo de urgencia: "
                + recargoUrgencia);

        System.out.println("Nivel de prioridad: "
                + nivelPrioridad);

        System.out.println("Costo de entrega: "
                + calcularCostoEntrega());
    }


}
