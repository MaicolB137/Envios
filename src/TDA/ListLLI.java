/**
 * Paquete adts en el que se encuentra la estructura de datos ListLLI.
 */
package TDA;
import Logic.Caja;
import Logic.SelectionEnvios;
import java.util.Iterator;
/**
 * Clase pública que crea una Lista con nodos doblemente enlazados.
 * @author Michael Bohorquez, Alejandro Bernal, Simon Sanmiguel, Juan Mesa.
 */
public class ListLLI<Item> implements Iterable<Item> {
    Node first, last;
    int count;
    /**
     * Constructor de la clase. Es llamado cuando un objeto de la clase es creado.
     */
    public ListLLI() {
        first = null;
        last = null;
        count = 0;
    }
    /**
     * Clase Node que especifica los atributos de un nodo.
     */
    private class Node {
        Item item;
        Node next;
        Node previous;
    }
    
    public void toArray(){
        Caja sortingArray [] = new Caja [count];
        for (int i = 0; i < sortingArray.length; i++) 
            sortingArray [i] = (Caja) unlistFirst();
        first = null; last = null;
        SelectionEnvios.sort(sortingArray);
        for (int i = 0; i < sortingArray.length; i++) {
            enlistLast((Item) sortingArray [i]);
        }
    }
    /**
     * Agregar un nuevo nodo a la lista en la primera posición de la misma.
     * @param item item que va a ser enlistado.
     */
    public void enlistFirst(Item item) {
        Node oldfirst = first;
        first = new Node();
        first.item = item;
        first.next = oldfirst;
        if (isEmpty()) {
            last = first;
        } else {
            oldfirst.previous = first;
        }
        first.previous = null;
        count++;
    }
    /**
     * Si la lista está vacía, el nuevo nodo se convierte en el primero y en el último de la lista.
     * Si la lista no está vacía, el nuevo nodo se convierte en el último de la lista.
     * @param item Recibe el item que va a ser agregado a la lista.
     */
    public void enlistLast(Item item) {

        Node oldLast = last;
        last = new Node();
        last.item = item;
        if (isEmpty()) {
            first = last;
        } else {
            oldLast.next = last;
            last.previous = oldLast;
        }
        count++;
    }
    /**
     * Toma el item y la posición dada por el usuario y los usa para enlistar un nuevo Nodo.
     * @param item Es el item que recibe el método para ser enlistado.
     * @param pos La posición recibida en la cual va a ser enlistado el item.
     */
    public void enlistAny(Item item, int pos) {
        if (pos <= 0) {
            enlistFirst(item);
            return;
        }
        if (pos >= count) {
            enlistLast(item);
            return;
        }
        Node nextNode = first;
        for (int i = 0; i < pos; i++) {
            nextNode = nextNode.next;
        }
        Node newNode = new Node();
        nextNode.previous.next=newNode;
        newNode.previous=nextNode.previous;
        newNode.next=nextNode;
        nextNode.previous=newNode;
        newNode.item=item;
        count++;
    }
    /**
     * Deslista el primer item de la lista y lo retorna.
     * @return Retorna el item almacenado en el primer nodo.
     */
    public Item unlistFirst() {
        Node current = first;
        if (first==last) {
            first = null;
            last = null;
        }
        else{
            first.next.previous = null;
            first=first.next;
        }
        count--;
        return current.item;
    }
    /**
     * Deslista el último item de la lista y lo retorna.
     * @return Retorna el item almacenado en el último nodo.
     */
    public Item unlistLast() {
        Node current = last;
        if (first==last) {
            last = null;
            first = null;
        }
        else{
            last.previous.next=null;
            last=last.previous;
        }
        count--;
        return current.item;
    }
    /**
     * Toma un entero como parametro para deslistar en esa posición.
     * @param pos Parámetro posición usado para deslistar el item en la misma.
     * @return Retorna el item deslistado.
     */
    public Item unlistAny(int pos) {
        if (pos<=0) {
            return unlistFirst();
        }
        if (pos >= count-1) {
            return unlistLast();
        }
        Node current = first;
        for (int i = 0; i < pos; i++) {
            current = current.next;
        }
        Item temp = current.item;
        current.previous.next=current.next;
        current.next.previous=current.previous;
        count--;
        return temp;
    }
    /**
     * Obtiene el item según la posición dada.
     * @param pos Parámetro para obtener el item en esa posición
     * @return Retorna el item obtenido al realizar la búsqueda.
     */
    public Item obtainItem(int pos){
        Node current = first;
        for (int i = 0; i < pos; i++) {
            current = current.next;
        }
        return current.item;
    }
    /**
     * Esta función toma un elemento (item) y un String (Stop) como parámetros. Luego recorre la lista
     * hasta que encuentra el String stop. Luego enlista el elemento item antes del stop.
     * @param item el elemento a enlistar
     * @param stop String en donde se determina cuándo parar para insertar el item en esa posición.
     */
    public void enlistBeforeItem(Item item, String stop){
        Node current=first;
        int pos=0;
        while(!stop.equalsIgnoreCase(current.item.toString())){
            current=current.next;
            pos++;
        }
        enlistAny(item,pos);
    }
    /**
     * Toma un String como argumento y devuelve el elemento que coincide con stop.
     * @param stop String usado para detener el ciclo
     * @return El item que se deslistó.
     */
    public Item unlistByItem(String stop){
        Node current=first;
        int pos=0;
        while(!stop.equalsIgnoreCase(current.item.toString())){
            current=current.next;
            pos++;
        }
        return unlistAny(pos);
    }
    /**
     * Verifica si la lista está vacía o no.
     * @return El método isEmpty() devuelve un valor booleano (true || false).
     */
    public boolean isEmpty() {
        return count == 0;
    }
    /**
     * Devuelve el número de elementos de la lista.
     * @return El número de elementos en la lista.
     */
    public int size() {
        return count;
    }
    /**
     * La función iterator() devuelve un objeto iterador que itera sobre los elementos de la lista
     * vinculada.
     * @return Un objeto iterador.
     */
    @Override
    public Iterator<Item> iterator() {
        return new LLIterator();
    }
    /**
     * La clase LLIterator implementa la interfaz Iterator y tiene un método hasNext() y next()
     */
    private class LLIterator implements Iterator<Item> {

        Node current = first;
        /**
         * Comprueba si el nodo actual es null o no.
         * @return El nodo actual.
         */
        @Override
        public boolean hasNext() {
            return current != null;
        }
        /**
         * La función next() devuelve el elemento del nodo actual y luego establece el nodo actual en
         * el siguiente nodo.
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