/*
 Paquete Client que contiene la clase principal de la aplicación
*/
package Client;
import TDA.*;
import Logic.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
/**
 * Clase pública Envíos del main.
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 */
public class Envios {
    /**
     * Método main por el que empieza la ejecución del programa.
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        ListLLI<Caja> norte = new ListLLI();
        ListLLI<Caja> sur = new ListLLI();
        ListLLI<Caja> oriente = new ListLLI();
        ListLLI<Caja> occidente = new ListLLI();
        ListLLI<Caja> centro = new ListLLI();

        StackLLI<Caja> camionNorte = new StackLLI();
        StackLLI<Caja> camionSur = new StackLLI();
        StackLLI<Caja> camionOriente = new StackLLI();
        StackLLI<Caja> camionOccidente = new StackLLI();
        StackLLI<Caja> camionCentro = new StackLLI();

        BagLLI<Registro> maleta = new BagLLI();

        QueueLLI<Caja> entrada = new QueueLLI();

        int opcion = 0, despachos = 2;
        boolean continua = true;
        LocalDate fecha = LocalDate.now();

        System.out.println("Bienvenido a UPC envios\n"
                + fecha + "\n"
                + "Recuerde que solo se permiten 2 despachos al dia.");

        while (true) {
            do {
                try {
                    continua = false;
                    System.out.println("\n" + "Despachos restantes hoy: " + despachos);
                    System.out.println("\nIngrese una opcion: \n"
                            + "1. Registrar paquete\n"
                            + "2. Mandar a bodega\n"
                            + "3. Mandar a camiones\n"
                            + "4. Despachar camiones\n"
                            + "5. Cerrar turno diario\n"
                            + "6. Obtener estadisticas por fecha\n"
                            + "7. Salir");
                 opcion=in.nextInt();
                    switch (opcion) {
                        case 1:
                            in.nextLine();
                            System.out.println("Ingrese en el siguiente orden la informacion solicitada separada por espacios: \n"
                                    + "Ancho, largo, alto, peso, zona de envio, distancia, destinatario, nombre de quien envia");
                            String data = in.nextLine();
                            String datos[] = data.split(" ");
                         
                            if(datos.length>=0 && datos.length<9){
                                if(datos[4].equalsIgnoreCase("norte") || datos[4].equalsIgnoreCase("sur") || datos[4].equalsIgnoreCase("centro") 
                                   || datos[4].equalsIgnoreCase("oriente") || datos[4].equalsIgnoreCase("occidente")){
                                    Caja caja = new Caja(Integer.parseInt(datos[0]), Integer.parseInt(datos[1]), Integer.parseInt(datos[2]), Double.parseDouble(datos[3]),
                                                datos[4], Integer.parseInt(datos[5]), datos[6], datos[7], fecha);
                                    entrada.enqueue(caja);
                                    maleta.add(new Registro(datos[4], datos[7], datos[6], Integer.parseInt(datos[3]), Integer.parseInt(datos[5]), caja.getCosto(), fecha));
                                }else
                                        throw new IllegalArgumentException("Zona de envío no existe, por favor ingrese una zona valida!");
                            }else
                                throw new IllegalArgumentException("Ingrese los datos pedidos ni mas ni menos datos!");
                             break;
                        case 2:
                            if (!entrada.isEmpty()) {
                                for (Caja i : entrada) {
                                    Caja temporal = entrada.dequeue();
                                    switch (temporal.getZona().toLowerCase()) {
                                        case "norte":
                                            norte.enlistLast(temporal);
                                            break;
                                        case "sur":
                                            sur.enlistLast(temporal);
                                            break;
                                        case "oriente":
                                            oriente.enlistLast(temporal);
                                            break;
                                        case "occidente":
                                            occidente.enlistLast(temporal);
                                            break;
                                        case "centro":
                                            centro.enlistLast(temporal);
                                            break;
                                    }
                                }
                                System.out.println("Paquetes enviados a bodega con éxito");
                            } else {
                                System.out.println("No hay paquetes para guardar en bodega");
                            }
                            System.out.println("Estado de las bodegas:\n"
                                    + "Norte: ");
                            for (Caja n : norte) {
                                System.out.println(" " + n);
                            }
                            System.out.println("Sur:");
                            for (Caja s : sur) {
                                System.out.println(" " + s);
                            }
                            System.out.println("Oriente:");
                            for (Caja o : oriente) {
                                System.out.println(" " + o);
                            }
                            System.out.println("Occidente:");
                            for (Caja oc : occidente) {
                                System.out.println(" " + oc);
                            }
                            System.out.println("Centro:");
                            for (Caja c : centro) {
                                System.out.println(" " + c);
                            }
                            norte.toArray();
                            sur.toArray();
                            centro.toArray();
                            oriente.toArray();
                            occidente.toArray();
                            System.out.println("Estado de las bodegas ordenadas:\n"
                                    + "Norte: ");
                            for (Caja n : norte) {
                                System.out.println(" " + n);
                            }
                            System.out.println("Sur:");
                            for (Caja s : sur) {
                                System.out.println(" " + s);
                            }
                            System.out.println("Oriente:");
                            for (Caja o : oriente) {
                                System.out.println(" " + o);
                            }
                            System.out.println("Occidente:");
                            for (Caja oc : occidente) {
                                System.out.println(" " + oc);
                            }
                            System.out.println("Centro:");
                            for (Caja c : centro) {
                                System.out.println(" " + c);
                            }
                            break;
                        case 3:
                            if (despachos == 0) {
                                System.out.println("No hay camiones disponibles para hoy debido a que ya se hicieron 2 despachos\n"
                                                    + "esperando al siguiente dia...");
                                fecha = fecha.plusDays(1);
                                despachos = 2;
                                System.out.println(fecha);
                                break;
                            } else {
                                if (!norte.isEmpty() || !sur.isEmpty() || !oriente.isEmpty() || !occidente.isEmpty() || !centro.isEmpty()) {
                                    for (Caja n : norte) {
                                        camionNorte.push(norte.unlistFirst());
                                    }
                                    for (Caja s : sur) {
                                        camionSur.push(sur.unlistLast());
                                    }
                                    for (Caja o : oriente) {
                                        camionOriente.push(oriente.unlistLast());
                                    }
                                    for (Caja oc : occidente) {
                                        camionOccidente.push(occidente.unlistLast());
                                    }
                                    for (Caja c : centro) {
                                        camionCentro.push(centro.unlistLast());
                                    }
                                    System.out.println("Paquetes cargados con exito en camiones, listos para despacho");
                                    break;
                                }
                                System.out.println("No hay paquetes que montar en camiones");
                                break;
                            }
                        case 4:
                            if (!camionNorte.isEmpty() || !camionSur.isEmpty() || !camionOriente.isEmpty() || !camionOccidente.isEmpty() || !camionCentro.isEmpty()) {
                                for (Caja n : camionNorte) {
                                    System.out.println("El camion del norte entrego el paquete: " + camionNorte.pop());
                                }
                                for (Caja s : camionSur) {
                                    System.out.println("El camion del sur entrego el paquete: " + camionSur.pop());
                                }
                                for (Caja o : camionOriente) {
                                    System.out.println("El camion de oriente entrego el paquete: " + camionOriente.pop());
                                }
                                for (Caja oc : camionOccidente) {
                                    System.out.println("El camion de occidente entrego el paquete: " + camionOccidente.pop());
                                }
                                for (Caja c : camionCentro) {
                                    System.out.println("El camion del centro entrego el paquete: " + camionCentro.pop());
                                }
                                despachos--;
                                break;
                            }
                            System.out.println("No hay paquetes que despachar en los camiones");
                            break;
                        case 5:
                            System.out.println("Esperando al siguiente dia...");
                            fecha = fecha.plusDays(1);
                            System.out.println(fecha);
                            despachos = 2;
                            break;
                        case 6:
                            double sumPesosNorte = 0.0,
                             sumPaquetesNorte = 0.0,
                             sumCostoNorte = 0.0;
                            double sumPesosSur = 0.0,
                             sumPaquetesSur = 0.0,
                             sumCostoSur = 0.0;
                            double sumPesosOriente = 0.0,
                             sumPaquetesOriente = 0.0,
                             sumCostoOriente = 0.0;
                            double sumPesosOccidente = 0.0,
                             sumPaquetesOccidente = 0.0,
                             sumCostoOccidente = 0.0;
                            double sumPesosCentro = 0.0,
                             sumPaquetesCentro = 0.0,
                             sumCostoCentro = 0.0;

                            LocalDate ingreso;
                            if (!maleta.isEmpty()) {
                                System.out.println("Ingrese la fecha de la que desea obtener sus estadisticas:\n"
                                        + "(Ingrese la fecha con el siguiente formato: yyyy-mm-dd)");
                                ingreso = LocalDate.parse(in.next());

                                for (Registro r : maleta) {
                                    if (ingreso.equals(r.getFecha())) {
                                        switch (r.getZona().toLowerCase()) {
                                            case "norte":
                                                sumPesosNorte += r.getPeso();
                                                sumCostoNorte += r.getCostos();
                                                sumPaquetesNorte++;
                                                break;
                                            case "sur":
                                                sumPesosSur += r.getPeso();
                                                sumCostoSur += r.getCostos();
                                                sumPaquetesSur++;
                                                break;
                                            case "oriente":
                                                sumPesosOriente += r.getPeso();
                                                sumCostoOriente += r.getCostos();
                                                sumPaquetesOriente++;
                                                break;
                                            case "occidente":
                                                sumPesosOccidente += r.getPeso();
                                                sumCostoOccidente += r.getCostos();
                                                sumPaquetesOccidente++;
                                                break;
                                            case "centro":
                                                sumPesosCentro += r.getPeso();
                                                sumCostoCentro += r.getCostos();
                                                sumPaquetesCentro++;
                                                break;
                                        }
                                    }
                                }
                                System.out.println("Las estadisticas del " + ingreso + " son:\n"
                                        + "Norte: \n"
                                        + "Peso total: " + sumPesosNorte + " Kg\n"
                                        + "Total de paquetes despachados: " + sumPaquetesNorte + "\n"
                                        + "Costo total: $" + sumCostoNorte + "\n"
                                        + "Sur: \n"
                                        + "Peso total: " + sumPesosSur + " Kg\n"
                                        + "Total de paquetes despachados: " + sumPaquetesSur + "\n"
                                        + "Costo total: $" + sumCostoSur + "\n"
                                        + "Oriente: \n"
                                        + "Peso total: " + sumPesosOriente + " Kg\n"
                                        + "Total de paquetes despachados: " + sumPaquetesOriente + "\n"
                                        + "Costo total: $" + sumCostoOriente + "\n"
                                        + "Occidente: \n"
                                        + "Peso total: " + sumPesosOccidente + " Kg\n"
                                        + "Total de paquetes despachados: " + sumPaquetesOccidente + "\n"
                                        + "Costo total: $" + sumCostoOccidente + "\n"
                                        + "Centro: \n"
                                        + "Peso total: " + sumPesosCentro + " Kg\n"
                                        + "Total de paquetes despachados: " + sumPaquetesCentro + "\n"
                                        + "Costo total: $" + sumCostoCentro + "\n");
                                sumPesosNorte = 0.0;
                                sumPaquetesNorte = 0.0;
                                sumCostoNorte = 0.0;
                                sumPesosSur = 0.0;
                                sumPaquetesSur = 0.0;
                                sumCostoSur = 0.0;
                                sumPesosOriente = 0.0;
                                sumPaquetesOriente = 0.0;
                                sumCostoOriente = 0.0;
                                sumPesosOccidente = 0.0;
                                sumPaquetesOccidente = 0.0;
                                sumCostoOccidente = 0.0;
                                sumPesosCentro = 0.0;
                                sumPaquetesCentro = 0.0;
                                sumCostoCentro = 0.0;
                            } else {
                                System.out.println("No hay registros para ninguna fecha");
                            }
                            break;
                        case 7:
                            System.exit(0);
                        default:
                            System.out.println("Opción incorrecta, intente de nuevo:");
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Ingrese todos los datos!");
                } catch (InputMismatchException e) {
                    System.out.println("Ingrese una opcion valida! Verifique que lo que vaya a ingresar sea un valor númerico");
                    in.next();
                    continua = false;
                } catch (NumberFormatException e) {
                    System.out.println("Ingrese datos validos!");
                } catch (IllegalArgumentException e) {
                      System.out.println(e.getMessage());
                }catch(DateTimeParseException e){
                    System.out.println("Ingrese una fecha existente");
                }
            } while (continua);
        }
    }
}