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
public class GenericIterableResizingQueue<Item> implements Iterable<Item> {
    private Item a[];
    private int count, inicio, fin;
    /**
     * Constructor encargado de inicializar variables count, inicio, fin y arreglo a[]
     */
    public GenericIterableResizingQueue() {
        a = (Item[]) new Object[1];
        count = 0;
        inicio = 0;
        fin = 0;
    }
    /**
     * Método enqueue se encarga de poner en orden FIFO (First In First Out) los
     * datos que vayan entrando.
     * @param item Recibe el item de tipo Item como parametro a encolar.
     */
    public void enqueue(Item item) {
        if (count == a.length) {
            resize(a.length * 2);
        }
        a[fin++] = item;
        fin %= a.length;
        count++;
    }
    /**
     * Método dequeue elimina el primer dato ingresado en la cola sin antes
     * guardarlo y retornarlo, utilizando FIFO (First In First Out).
     * @return bckUp, copia del dato eliminado de la cola y lo retorna.
     */
    public Item dequeue() {
        if (count > 0 && count <= a.length / 4) {
            resize(a.length / 2);
        }
        Item bckUp = a[inicio];
        a[inicio++] = null;
        inicio %= a.length;
        count--;
        return bckUp;
    }
    /**
     * Método isEmpty verifica si el arreglo a[] está vacío o no.
     * @return Retorna true o false, de acuerdo con la condición: count==0.
     */
    public boolean isEmpty() {
        return count == 0;
    }
    /**
     * Método size utilizado para conocer la cantidad de elementos o items
     * existentes en la pila.
     *
     * @return Retorna la variable count, la cual almacena la cantidad de items
     * agregados a la pila.
     */
    public int size() {
        return count;
    }
    /**
     * Método resize se encarga de redimensionar el arreglo a[], ya sea
     * aumentándolo al doble o reduciendolo a un cuarto del tamaño original.
     *
     * @param Cap Recibe variable cap de tipo int encargada de determinar el
     * nuevo tamaño del arreglo a[].
     */
    private void resize(int Cap) {
        Item temp[] = (Item[]) new Object[Cap];
        for (int i = 0; i < count; i++) {
            temp[i] = a[(inicio + i) % a.length];
        }
        inicio = 0;
        fin = count;
        a = temp;
    }
    /**
     * Método iterador de la interfaz Iterator.
     * @return Retorna un nuevo objeto de la clase ArrayIterator.
     */
    @Override
    public Iterator<Item> iterator() {
        return new ArrayIterator();
    }
    /**
     * Clase anidada encargada de ser el iterador de la cola.
     */
    private class ArrayIterator implements Iterator<Item> {
        int i = 0;
        int c = count;
        /**
         * Método hasNext encargado de verificar que exista un valor siguiente en la cola y asímismo retornar verdadero o falso dependiendo de cual sea el resultaqdo de i<c;
         * @return verdadero o falso dependiendo de si existe un dato próximo o no.
         */
        @Override
        public boolean hasNext() {
            return i < c;
        }
        /**
         * Método next retorna el valor en la posicion recorrida.
         * @return retorna el valor de la posicion recorrida.
         */
        @Override
        public Item next() {
            Item temp = a[(i + inicio) % a.length];
            i++;
            return temp;
        }
    }
}