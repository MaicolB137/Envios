/**
 * Paquete que contiene la clase maleta
 */
package TDA;
import java.util.Iterator;
/**
 * Clase pública para crear la maleta
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 */
public class GenericIterableResizingBag <Item> implements Iterable <Item>{
    private Item a[];
    private int count; 
    /**
     * Constructor encargado de inicializar la variables count y el arreglo a[].
     */
    public GenericIterableResizingBag() {
        a = (Item[]) new Object [1];
        count = 0;
    }
    /**
     * Método que agrega un elemento al final de la maleta. 
     * @param item el elemento que se agregará a la maleta
     */
    public void add(Item item) {
        if(count == a.length)
            resize(a.length*2);
        a[count++] = item;
    }
    /**
     * Método que redimensiona la cantidad de elementos que caben en la maleta.
     * @param cap la nueva cantidad de elementos deseada para la maleta
     */
    private void resize(int cap){
        Item temp[] = (Item[]) new Object[cap];
        for (int i = 0; i < count; i++) 
            temp[i] = a[i];
        a = temp;
    }
    /**
     *  Método encargado de verificar si esta vacía la maleta o no.
     * @return retorna verdadero si la maletaestá vacía, de lo contrario falso
     */
    public boolean isEmpty(){
        return count==0;
    }
    /**
     * M´étodo para saber la cantidad de elementos que hay en la melta
     * @return retorna el contador con la cantidad de elementos dentro de la maleta
     */
    public int Size(){
        return count;
    }
    /**
     * Método que retorna un nuevo ArrayIterator para recorrer la maleta.
     * @return retorna el arregle del iterator
     */
    @Override
    public Iterator<Item> iterator() {
        return new ArrayIterator();
    }
    /**
     * Clase anidada encargada de ser el iterador de la maleta.
     */
    private class ArrayIterator implements Iterator<Item> {
        int i = 0;
        int c = count;
        
        /**
         * Método hasNext encargado de retornar verdadero si hay mas elementos por recorrer.
         * @return retorna verdadero si la iteración tiene más elementos, de lo contrario falso
         */
        @Override
        public boolean hasNext() {
            return i<c;
        }
        /**
         * Método next retorna el valor en la posicion recorrida.
         * @return retorna el valor de la posicion recorrida.
         */
        @Override
        public Item next() {
            Item temp = a[i%a.length];
            i++;
            return temp ;
        }
    }
}