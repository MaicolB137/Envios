/**
 * Paquete Logic que contiene la clase Registro
 */
package Logic;
import java.time.LocalDate;
/**
 * Clase pública Registro para crear y declarar el Regsitro de las cajas despachadas.
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 */
public class Registro {
    String nombreDelQueEnvia, nombreDelQueRecibe, zona;
    LocalDate fecha;
    double peso, costos;
    int distancia;
    /**
     * Constructor de la clase Registro encargado de inicializar todos los parametros recibidos al crear un nuevo registro.
     * @param zona La zona a donde fue la caja
     * @param nombreEnvio El nombre de la persona que envia
     * @param nombreDelQueRecibe El nombre de la persona que recibe la caja
     * @param peso El peso de la caja
     * @param distancia La distancia recorrida
     * @param costos El costo del envio
     * @param fecha La fecha de envio de la caja
     */
    public Registro(String zona,String nombreEnvio, String nombreDelQueRecibe, double peso, int distancia, double costos, LocalDate fecha) {
        this.zona = zona;
        this.nombreDelQueEnvia = nombreEnvio;
        this.nombreDelQueRecibe = nombreDelQueRecibe;
        this.peso = peso;
        this.distancia = distancia;
        this.costos = costos;
        this.fecha = fecha;
    }
    /**
     * Método encargado de devolver la zona donde fue entregada la caja
     * @return retorna la zona a donde fue la caja
     */
    public String getZona() {
        return zona;
    }
    /**
     * Método encargado de devolver cuando pesa la caja
     * @return retorna el peso de la caja 
     */
    public double getPeso() {
        return peso;
    }
    /**
     * Método encargardo de devolver cuánto fue el costo de envío de la caja.
     * @return Retorna el costo del envío de la caja
     */
    public double getCostos() {
        return costos;
    }
    /**
     * Método encargado de devolver la fecha de envio de la caja
     * @return retorna la fecha de envio de la caja
     */
    public LocalDate getFecha() {
        return fecha;
    }
}