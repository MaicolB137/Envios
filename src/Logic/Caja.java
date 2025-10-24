/*
paquete que contiene la clase Caja
*/
package Logic;
import java.time.LocalDate;
/**
 * Clase pública Caja para crear y declarar la caja
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa. 
 */
public class Caja implements Comparable<Caja>{
    private int ancho,largo,alto,distancia;
    private double pesoReal, costo, pesoVolumetrico;
    private String zona,destinatario,nombre;
    private LocalDate fecha;
    /**
    * Constructor de la clase Caja encargado de inicializar todos los parametros recibidos al crear una nueva Caja y aparte asignar valores a pesoVolumétrico y a costo.
    * @param ancho El ancho de la caja
    * @param largo El largo de la caja
    * @param alto El alto de la caha
    * @param pesoReal El peso Real de la caja
    * @param fecha La fecha asignada a la caja
    * @param zona La zona a donde va la caja
    * @param distancia La distancia a la que va la caja
    * @param nombre El nombre del remitente de la caja
    */
    public Caja(int ancho, int largo, int alto, double pesoReal, String zona, int distancia, String destinatario, String nombre, LocalDate fecha) {
        this.ancho = ancho;
        this.largo = largo;
        this.alto = alto;
        this.pesoReal = pesoReal;
        this.fecha = fecha;
        this.zona = zona;
        this.distancia = distancia;
        this.destinatario = destinatario;
        this.nombre = nombre;
        pesoVolumetrico=pesoVolumetrico();
        costo=costo();
    }
    /**
     * Método encargado de calcular el peso volumétrico de la caja.
     * @return retorna el peso volumetrico de la caja ingresada 
     */
    private double pesoVolumetrico() {
        return ancho*largo*alto/5000;
    }
    /**
     * Método encargado de calcular  el costo del envío.
     * @return retorna el calculo del costo de envío de la caja en base a su peso
     */
    private double costo() {
        return pesoVolumetrico>pesoReal?pesoVolumetrico*2:pesoReal*2;
    }
    /**
     * Método encargado de devolver el peso voulmetrico de la caja
     * @return retorna el peso volumétrico de la caja
     */
    public double getPeso() {
        return pesoVolumetrico;
    }
    /**
     * Método encargado de devolver el costo de envio de la caja
     * @return retorna el costo del envio de la caja
     */
    public double getCosto() {
        return costo;
    }
    /**
     * Método encargado de devolver la distancia de reocrrido de la caja
     * @return retorna la distancia a recorrer de la caja
     */
    public int getDistancia() {
        return distancia;
    }
    /**
     * Método encargado de devolver la zona a donde va la caja
     * @return retorna la zona a donde va la caja
     */
    public String getZona() {
        return zona;
    }
    /**
     * Método encargado de devolver una cadena de caracteres String con los datos que contiene la caja
     * @return retorna lo que tiene la caja (String).
     */
    @Override
    public String toString() {
        return "Caja{" + "ancho=" + ancho + ", largo=" + largo + ", alto=" + alto + ", peso real=" + pesoReal + ", peso volumetrico=" + pesoVolumetrico + ", costo=" + costo + ", fecha=" + fecha + ", zona=" + zona + ", distancia=" + distancia + ", destinatario=" + destinatario + ", nombre de quien envia=" + nombre + '}';
    }

    @Override
    public int compareTo(Caja that) {
        if (distancia > that.distancia) return +1;
        if (distancia < that.distancia) return -1;
        return 0;
    }
}