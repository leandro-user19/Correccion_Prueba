import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===INFORMACION INICIAL DE DRONES====");
        System.out.println("---Dron Liviano---");

        DronLiviano d1= new DronLiviano();
        d1.mostrarInformacion();
        System.out.println("\n");


        System.out.println("---Dron Liviano---");

        DronCarga d2= new DronCarga();
        d2.mostrarInformacion();
        System.out.println("\n");


        System.out.println("---Dron Liviano---");

        DronEmergencia d3= new DronEmergencia();
        d3.mostrarInformacion();
        System.out.println("\n");

        System.out.println("===== INGRESO DE NUEVOS DATOS =====");

        System.out.println("¿Qué dron desea actualizar?");
        System.out.println("1. Dron Liviano");
        System.out.println("2. Dron Carga");
        System.out.println("3. Dron Emergencia");

        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        Dron dron = null;

        switch(opcion){

            case 1:
                dron = new DronLiviano();
                break;

            case 2:
                dron = new DronCarga();
                break;

            case 3:
                dron = new DronEmergencia();
                break;

            default:
                System.out.println("Opción inválida");
                return;
        }

        System.out.print("\nIngrese distancia (km): ");
        dron.setDistanciaKm(sc.nextDouble());

        System.out.print("Ingrese peso del paquete (kg): ");
        dron.setPesoPaquete(sc.nextDouble());

        System.out.print("Ingrese horas de vuelo: ");
        dron.setHorasVuelo(sc.nextDouble());

        if(dron instanceof DronEmergencia){

            System.out.print("Ingrese nivel de prioridad (1-3): ");

            int prioridad = sc.nextInt();

            ((DronEmergencia) dron).setNivelPrioridad(prioridad);
        }

        if(dron.validarDatos()){

            System.out.println("\nLos datos cumplen con las validaciones.");

            System.out.print("¿Desea guardar los cambios? (s/n): ");

            char respuesta = sc.next().charAt(0);

            if(respuesta == 's' || respuesta == 'S'){

                System.out.println("\nDatos actualizados correctamente.");

                System.out.println("\n===== INFORMACIÓN =====");

                dron.mostrarInformacion();

                System.out.println("Costo total: "
                        + dron.calcularCostoEntrega());

            }else{

                System.out.println("\nCambios cancelados.");
            }

        }else{

            System.out.println("\nLos datos NO cumplen las validaciones.");
        }
    }
}





