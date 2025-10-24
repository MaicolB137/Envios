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
public class GenericIterableResizingStack <Item> implements Iterable <Item>{
    private Item a [];
    private int count;
     /**
     * Constructor encargado de inicializar la variables count y el arreglo a[].
     */
    public GenericIterableResizingStack(){
        a = (Item[]) new Object [1];
        count = 0;
    }
     /**
     * Método push encargado de posicionar el Item recibido al final de la pila, es decir, en la posicion count del arreglo a[].
     * @param item Item que recibe el método push para efectuar la adición del mismo en la pila.
     */
    public void push(Item item){
        if(count == a.length)
            resize(a.length*2);
        a[count++] = item;
    }
     /**
     * Método pop encargado de sacar el último elemento agregado a la pila y retornarlo para su uso.
     * @return Retorna el último item agregado a la pila, usando de este modo la técnica LIFO (Last In First Out).
     */
    public Item pop (){
        if(count <= a.length / 4 && count > 0)
            resize(a.length/2);
        return a[--count];
    }
     /**
     * Método peak encargado de retornar el último item de la pila.
     * @return Retorna el último item adicionado a la pila.
     */
    public Item peak(){
        return a[count-1];
    }
     /**
     * Método isEmpty encargado de decir si la pila está vacía o no.
     * @return Retorna true o false, de acuerdo con la condición: count==0.
     */
    public boolean isEmpty(){
        return count==0;
    }
    /**
     * Método size utilizado para conocer la cantidad de elementos o items existentes en la pila.
     * @return Retorna la variable count, la cual almacena la cantidad de items agregados a la pila.
     */
    public int Size(){
        return count;
    }
    /**
     * Méodo resize se encarga de redimensionar el arreglo a[], ya sea aumentándolo al doble o reduciendolo a un cuarto del tamaño original.
     * @param Cap Variable cap de tipo int encargada recibida para determinar el nuevo tamaño del arreglo a[].
     */
    private void resize(int maxCap){
        Item temp[] = (Item[]) new Object[maxCap];
        for (int i = 0; i < count; i++) 
            temp[i] = a[i];
        a = temp;
    }
    /**
     * Método iterador de la interfaz Iterator.
     * @return Retorna un nuevo objeto de la clase ArrayIterator.
     */
    @Override
    public Iterator<Item> iterator() {
        return new ReverseArrayIterator();
    }
     /**
     * Clase anidada encargada de ser el iterador de la pila.
     */
    private class ReverseArrayIterator implements Iterator <Item>{
        int i = count;
        /**
         * Método hasNext verifica si existe un valor en la posicion a recorrer o no. Y retorna verdadero en caso de tener un valor, o falso si es null.
         * @return verdadero en caso de tener un valor, falso si es null.
         */
        @Override
        public boolean hasNext() {
            return i>0;
        }
        /**
         * Método next retorna el valor en la posicion recorrida.
         * @return Retorna el valor de la posicion recorrida.
         */
        @Override
        public Item next() {
            return a[--i];
        }
    }
}