public abstract class Dron {
    private String codigo;
    private String modelo;
    private double distanciaKm;
    private double pesoPaquete;
    private double horasVuelo;
    protected double costoBase;

    public Dron(){

    }

    public Dron(String codigo, String modelo, double distanciaKm, double pesoPaquete,
                double horasVuelo, double costoBase){
        this.codigo=codigo;
        this.modelo=modelo;
        this.distanciaKm=distanciaKm;
        this.pesoPaquete=pesoPaquete;
        this.horasVuelo=horasVuelo;
        this.costoBase=costoBase;
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo==null|| codigo.isEmpty()){
            throw new IllegalArgumentException("No puede estar vacio");
        }
        this.codigo=codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo==null|| modelo.isEmpty()){
            throw new IllegalArgumentException("No puede estar vacio");
        }
        this.modelo=modelo;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm<=0){
            throw new IllegalArgumentException("Distancia no aceptada");
        }
        this.distanciaKm=distanciaKm;
    }

    public double getPesoPaquete() {
        return pesoPaquete;
    }

    public void setPesoPaquete(double pesoPaquete) {
        if (pesoPaquete<=0){
            throw new IllegalArgumentException("Peso no aceptado");
        }
        this.pesoPaquete=pesoPaquete;
    }

    public double getHorasVuelo() {
        return horasVuelo;
    }

    public void setHorasVuelo(double horasVuelo) {
        if (horasVuelo<=0){
            throw new IllegalArgumentException("Horas no aceptadas");
        }
        this.horasVuelo=horasVuelo;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public abstract double calcularCostoEntrega();

    public abstract boolean validarDatos();

    public void mostrarInformacion(){
        System.out.println("codigo: "+getCodigo());
        System.out.println("modelo: "+getModelo());
        System.out.println("distancia: "+getDistanciaKm());
        System.out.println("peso del paquete: "+getPesoPaquete());
        System.out.println("Horas vuelo: "+getHorasVuelo());
        System.out.println("costo Base: "+costoBase);

    }
}
