//Grafo ponderado y no dirigido con listas de adyacencia. Los pesos son distancias en km.
public class Grafo {
    private Ubicacion primerVertice;
    private Ubicacion ultimoVertice;
    private int cantidadVertices;
    private int cantidadAristas;

    //Constructor.
    public Grafo() {
        this.primerVertice = null;
        this.ultimoVertice = null;
        this.cantidadVertices = 0;
        this.cantidadAristas = 0;
    }

    //Getters.
    public int getCantidadVertices() {
        return cantidadVertices;
    }

    public int getCantidadAristas() {
        return cantidadAristas;
    }

    public Ubicacion getPrimerVertice() {
        return primerVertice;
    }

    //Busca una ubicación por nombre; null si no existe.
    public Ubicacion buscarVertice(String nombre) {
        Ubicacion actual = primerVertice;
        while (actual != null) {
            if (actual.getNombre().equalsIgnoreCase(nombre)) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    //Inserta un vértice; false si ya existe el nombre.
    public boolean insertarVertice(Ubicacion nueva) {
        if (buscarVertice(nueva.getNombre()) != null) {
            return false;
        }
        nueva.setIndice(cantidadVertices);
        nueva.setSiguiente(null);
        if (primerVertice == null) {
            primerVertice = nueva;
        } else {
            ultimoVertice.setSiguiente(nueva);
        }
        ultimoVertice = nueva;
        cantidadVertices++;
        return true;
    }

    //Inserta la arista en los dos sentidos; false si no es válida o ya existe.
    public boolean insertarArista(Ubicacion a, Ubicacion b, double peso) {
        if (a == null || b == null || a == b || peso <= 0) {
            return false;
        }
        if (a.buscarArista(b) != null) {
            return false;
        }
        a.insertarArista(new Arista(b, peso));
        b.insertarArista(new Arista(a, peso));
        cantidadAristas++;
        return true;
    }

    //Dijkstra: camino más corto entre origen y destino; null si no hay camino. O(V^2 + E).
    public Camino caminoMasCorto(Ubicacion origen, Ubicacion destino) {
        int n = cantidadVertices;
        Ubicacion[] vertices = new Ubicacion[n];
        Ubicacion actual = primerVertice;
        while (actual != null) {
            vertices[actual.getIndice()] = actual;
            actual = actual.getSiguiente();
        }

        double[] distancia = new double[n];
        int[] previo = new int[n];
        boolean[] visitado = new boolean[n];
        for (int i = 0; i < n; i++) {
            distancia[i] = Double.POSITIVE_INFINITY;
            previo[i] = -1;
        }
        distancia[origen.getIndice()] = 0;

        for (int i = 0; i < n; i++) {
            //Toma el no visitado con menor distancia.
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!visitado[j] && distancia[j] != Double.POSITIVE_INFINITY
                        && (u == -1 || distancia[j] < distancia[u])) {
                    u = j;
                }
            }
            //Si no queda ninguno, el resto no se alcanza.
            if (u == -1) {
                break;
            }
            visitado[u] = true;
            if (u == destino.getIndice()) {
                break;
            }
            //Actualiza las distancias de los vecinos de u.
            Arista arista = vertices[u].getPrimeraArista();
            while (arista != null) {
                int v = arista.getDestino().getIndice();
                double nueva = distancia[u] + arista.getPeso();
                if (!visitado[v] && nueva < distancia[v]) {
                    distancia[v] = nueva;
                    previo[v] = u;
                }
                arista = arista.getSiguiente();
            }
        }

        int d = destino.getIndice();
        if (distancia[d] == Double.POSITIVE_INFINITY) {
            return null;
        }
        //Arma el camino yendo del destino al origen con los previos.
        int largo = 0;
        for (int k = d; k != -1; k = previo[k]) {
            largo++;
        }
        Ubicacion[] ruta = new Ubicacion[largo];
        int k = d;
        for (int i = largo - 1; i >= 0; i--) {
            ruta[i] = vertices[k];
            k = previo[k];
        }
        return new Camino(ruta, distancia[d]);
    }

    //Muestra cada ubicación y sus conexiones.
    public void mostrarMapa() {
        if (primerVertice == null) {
            System.out.println("El mapa no tiene ubicaciones.");
            return;
        }
        System.out.println("Mapa (" + cantidadVertices + " ubicaciones, " + cantidadAristas + " rutas, distancias en km):");
        Ubicacion actual = primerVertice;
        while (actual != null) {
            String conexiones = "";
            Arista arista = actual.getPrimeraArista();
            while (arista != null) {
                conexiones += arista.getDestino().getNombre() + " (" + String.format("%.1f", arista.getPeso()) + ")";
                if (arista.getSiguiente() != null) {
                    conexiones += ", ";
                }
                arista = arista.getSiguiente();
            }
            if (conexiones.isEmpty()) {
                conexiones = "sin conexiones";
            }
            System.out.println("  " + actual.getNombre() + " -> " + conexiones);
            actual = actual.getSiguiente();
        }
    }
}
