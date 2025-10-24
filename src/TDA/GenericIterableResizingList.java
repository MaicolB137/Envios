/**
 * Paquete TDA que contiene la clase genérica, iterable y redimensionable lista
 */
package TDA;
import java.util.Iterator;
/**
 *Clase pública para crear la lista
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 */
public class GenericIterableResizingList <Item> implements Iterable <Item>{
    private Item a[];
    private int count;
     /**
     * Constructor encargado de inicializar la variables count y el arreglo a[].
     */
    public GenericIterableResizingList() {
        a = (Item[]) new Object [1];
        count = 0;
    }
    /**
     * Agrega un elemento al final de la lista.
     * @param item el elemento a agregar
     */
    public void enlist(Item item) {
        if(count == a.length)
            resize(a.length*2);
        a[count++] = item;
    }
    /**
     * Saca de la lista el elemento en la posición especificada.
     * @param pos la posición del elemento a eliminar
     * @return retorna nulo al elemento eliminado, o nulo si la posición está fuera de los límites. 
     */
    public Item unlist(int pos) {
         if(count <= a.length / 4 && count > 0)
            resize(a.length/2);
        Item temp;
        if (!isEmpty()) {
            if (pos >= 0 && pos < count) {
                temp = a[pos];
                correrIzq(pos);
                count--;
                return temp;
            }
        }
        return null;
    }
    /**
     * Mueve los elementos del arreglo hacia la izquierda.
     * @param pos la posicion a partir de la cual se desplazan los elementos.
     */
    private void correrIzq(int pos) {
        for (int i = pos; i < count - 1; i++) {
            a[i] = a[i + 1];
        }
        a[count-1]=null;
    }
    /**
     * Redimensiona el tamaño de la lista
     * @param cap la nueva capacidad dada para el arreglo temp.
     */
    private void resize(int cap){
        Item temp[] = (Item[]) new Object[cap];
        for (int i = 0; i < count; i++) 
            temp[i] = a[i];
        a = temp;
    }
    /**
     * Devuelve verdadero si la lista está vacía y falso en caso contrario.
     * @return retorna la cantidad de elementos en la lista
     */
    public boolean isEmpty(){
        return count==0;
    }
    /**
     * Cantidad de elementos dentro de la lista
     * @return rentorna la cantidad de elementos dentro de la lista
     */
    public int Size(){
        return count;
    }
       /**
     * Retorna un iterador para recorrer la maleta.
     * @return retorna el arregle del iterator
     */
    @Override
    public Iterator<Item> iterator() {
        return new ArrayIterator();
    }
    /**
     * Clase anidada encargada de ser el iterador de la lista.
     */
    private class ArrayIterator implements Iterator<Item> {
        int i = 0;
        int c = count;
        /**
         * Método hasNext encargado de verificar que exista un valor siguiente en la lista y asímismo retornar verdadero o falso dependiendo de cual sea el resultaqdo de i<c;
         * @return verdadero o falso dependiendo de si existe un dato próximo o no.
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