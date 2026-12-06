//Tramo hacia otra ubicación con su distancia en km.
public class Arista {
    //Atributos.
    private final Ubicacion destino;
    private final double peso;
    private Arista siguiente;

    //Constructor.
    public Arista(Ubicacion destino, double peso) {
        this.destino = destino;
        this.peso = peso;
        this.siguiente = null;
    }

    //Getters.
    public Ubicacion getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    public Arista getSiguiente() {
        return siguiente;
    }

    //Setter.
    public void setSiguiente(Arista siguiente) {
        this.siguiente = siguiente;
    }
}
