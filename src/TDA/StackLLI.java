/**
 * Paquete para las clases de la estructura de datos PILA.
 */
package TDA;
import java.util.Iterator;
/**
 *Clase pública de estructura de datos para la pila.
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 * @param <Item> identificador de tipo para tener una pila generica.
 */
public class StackLLI <Item> implements Iterable <Item>{
    Node first;
    int count;
    /**
     * El constructor de la clase encargado de inicializar first y count.
     */
    public StackLLI(){
        first = null;
        count = 0;
    }
    /**
     * Crea una clase de nodo que tiene un elemento y un nodo siguiente.
     */
    private class Node {
        Item item;
        Node next;
    }
    /**
     * Empuja un elemento a la pila.
     * @param item el elemento que se agregará a la pila
     */
    public void push (Item item) {
        Node oldfirst = first;
        first = new Node();
        first.item = item;
        first.next = oldfirst;
        count++;
    }
    /**
     * Si la pila no está vacía, saque el primer elemento de la pila y devuélvalo. De lo contrario,
     * devuelve nulo.
     * @return El elemento que se extrajo de la pila.
     */
    public Item pop (){
        if(!isEmpty()){
            Item temp = first.item;
            first = first.next;
            count--;
            return temp;
        } else        
            return null;
    }
    /**
     * Devuelve el primer elemento de la pila.
     * @return El primer elemento en la pila.
     */
    public Item peak (){
        return first.item;
    }
    /**
     * Si el conteo es 0, entonces la pila está vacía y retorna true, de lo contrario retorna false.
     * @return El valor booleano de la expresión.
     */
    public boolean isEmpty (){
        return count == 0; // first == null
    }
    /**
     * Método encargado de retornar el tamaño de la pila.
     * @return El número de elementos en la pila.
     */
    public int size(){
        return count;
    }
   /**
    * La función iterator() devuelve un objeto iterador que itera sobre los elementos de la pila.
    * @return Un iterador de tipo Item.
    */
    @Override
    public Iterator<Item> iterator() {
        return new LLIterator();
    }
    /**
     * La clase LLIterator implementa la interfaz Iterator y tiene un método hasNext() y next().
     */
    private class LLIterator implements Iterator <Item>{
        Node current = first;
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
         * el siguiente nodo.
         * @return El siguiente elemento de la lista.
         */
        @Override
        public Item next() {
            Item temp = current.item;
            current = current.next;
            return temp;
        }        
    }
}