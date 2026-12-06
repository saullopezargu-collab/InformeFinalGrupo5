//Resultado de Dijkstra: la ruta y la distancia total.
public class Camino {
    //Atributos.
    private final Ubicacion[] ruta;
    private final double distancia;

    //Constructor.
    public Camino(Ubicacion[] ruta, double distancia) {
        this.ruta = ruta;
        this.distancia = distancia;
    }

    //Getters.
    public Ubicacion[] getRuta() {
        return ruta;
    }

    public double getDistancia() {
        return distancia;
    }

    @Override
    //Formato: A -> B -> C.
    public String toString() {
        String texto = "";
        for (int i = 0; i < ruta.length; i++) {
            texto += ruta[i].getNombre();
            if (i < ruta.length - 1) {
                texto += " -> ";
            }
        }
        return texto;
    }
}
