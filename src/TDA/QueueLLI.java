/**
 * Paquete para las clases de la estructura de datos y algoritmos para expresiones matemáticas.
 */
package TDA;
import java.util.Iterator;
/**
 * Clase pública de la estructura de datos queue (Cola).
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 * @param <Item> Identificador de tipo para tener una cola generica.
 */
public class QueueLLI <Item> implements Iterable <Item>{
    Node first;
    Node last;
    int count;

    /**
     * El constructor de la clase que inicializa firs, last y count.
     */
    public QueueLLI() {
        first=null;
        last = null;
        count = 0;
    }
    /**
     * Crea una clase de nodo que tiene un item y un nodo siguiente.
     */
    private class Node{
        Item item;
        Node next;
    }
    /**
     * La función poner en cola toma un elemento y lo agrega al final de la cola.
     * @param item el elemento que se agregará a la cola
     */
    public void enqueue (Item item){
        Node oldLast = last;
        last = new Node();
        last.item = item;
        if(isEmpty())
            first = last;
        else
            oldLast.next = last;
        oldLast=last.next;
        count++;
    }
    /**
     * La función de dequeue elimina el primer elemento de la cola y lo devuelve
     * @return El elemento que se quitó de la cola.
     */
    public Item dequeue(){
        Item temp = first.item;
        first = first.next;
        count--;
        if(isEmpty())
            last = null;
        return temp;
    }
    /**
     * Si el primer nodo es nulo, la cola está vacía y retorna true, sino, retorna false
     * @return El primer nodo en la cola enlazada.
     */
    public boolean isEmpty(){
        return first == null;
    }

    /**
     * Método encargado de retornar la cantidad de items que hay en la cola.
     * @return El número de elementos en la cola.
     */
    public int size (){
        return count;
    } 
    /**
     * La función iterator() devuelve un objeto iterador que itera sobre los elementos de la cola
     * @return Un objeto iterador.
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