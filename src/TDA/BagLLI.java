/**
 * Paquete que contiene la clase maleta
 */
package TDA;
import java.util.Iterator;
/**
 * Clase pública para crear la maleta
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 */
public class BagLLI <Item> implements Iterable <Item>{
    Node first;
    int count;
    /**
     *  El constructor de la clase que inicializa first y count.
     */
    public BagLLI() {
        first=null;
        count = 0;
    }
    /**
     * Un nodo es una clase que contiene un elemento, un puntero al siguiente nodo y un puntero al nodo
     * anterior.
     */
    private class Node{
        Item item;
        Node next;
        Node previous;
    }
    /**
     * El método toma un elemento y lo agrega al inicio de la maleta
     * @param item el elemento a agregar
     */
    public void add (Item item){
        Node oldFirst = first;
        first = new Node();
        first.item = item;
        first.next = oldFirst;
        count++;
    }
    /**
     * Si el primer nodo es nulo, la maleta está vacía
     * @return El primer nodo en la maleta enlazada.
     */
    public boolean isEmpty(){
        return first == null;
    }
    
   /**
    * Método que retorna el número de elementos en la maleta
    * @return El número de elementos en la maleta.
    */
    public int size (){
        return count;
    }
    /**
     * La clase LLIterator implementa la interfaz Iterator y tiene un método hasNext() y next()
     */
    @Override
    public Iterator<Item> iterator() {
        return new LLIterator();   
    }
    /**
     * La clase LLIterator implementa la interfaz Iterator y tiene un método hasNext() y next()
     */
    private class LLIterator implements Iterator<Item>{
        Node current=first;
        /**
         * Comprueba si el nodo actual es nulo o no.
         * @return El nodo actual.
         */
        @Override
        public boolean hasNext() {
            return current != null;
        }
        /**
         * La función next() devuelve el elemento del nodo actual y luego establece el nodo actual en
         * el siguiente nodo
         * @return El elemento en el nodo actual.
         */
        @Override
        public Item next() {
            Item temp = current.item;
            current = current.next;
            return temp;
        }
    }
}