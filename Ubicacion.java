//Vértice del grafo: nombre, sus aristas y la siguiente ubicación.
public class Ubicacion {
    //Atributos.
    private final String nombre;
    //Posición en el grafo (la usa Dijkstra).
    private int indice;
    private Arista primeraArista;
    private Ubicacion siguiente;

    //Constructor.
    public Ubicacion(String nombre) {
        this.nombre = nombre;
        this.indice = -1;
        this.primeraArista = null;
        this.siguiente = null;
    }

    //Getters.
    public String getNombre() {
        return nombre;
    }

    public int getIndice() {
        return indice;
    }

    public Arista getPrimeraArista() {
        return primeraArista;
    }

    public Ubicacion getSiguiente() {
        return siguiente;
    }

    //Setters.
    public void setIndice(int indice) {
        this.indice = indice;
    }

    public void setSiguiente(Ubicacion siguiente) {
        this.siguiente = siguiente;
    }

    //Inserta una arista al inicio.
    public void insertarArista(Arista nueva) {
        nueva.setSiguiente(primeraArista);
        primeraArista = nueva;
    }

    //Busca la arista hacia el destino; null si no existe.
    public Arista buscarArista(Ubicacion destino) {
        Arista actual = primeraArista;
        while (actual != null) {
            if (actual.getDestino() == destino) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
