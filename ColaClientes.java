
public class ColaClientes {
    private Cliente frente;
    private Cliente fin;
    private int tamano;
    //Grafo donde se agregan las ubicaciones.
    private final Grafo grafo;

    //Constructor.
    public ColaClientes(Grafo grafo) {
        this.grafo = grafo;
        this.frente = null;
        this.fin = null;
        this.tamano = 0;
    }

    //Revisa si está vacía.
    public boolean estaVacia() {
        return frente == null;
    }

    //Clientes en espera.
    public int getTamano() {
        return tamano;
    }

    //Agrega al final de la cola y mete su ubicación al grafo (si ya existía usa esa).
    public void encolar(Cliente nuevoCliente) {
        Ubicacion existente = grafo.buscarVertice(nuevoCliente.getUbicacion().getNombre());
        if (existente == null) {
            grafo.insertarVertice(nuevoCliente.getUbicacion());
        } else {
            nuevoCliente.setUbicacion(existente);
        }
        nuevoCliente.setSiguiente(null);
        if (frente == null) {
            frente = nuevoCliente;
        } else {
            fin.setSiguiente(nuevoCliente);
        }
        fin = nuevoCliente;
        tamano++;
    }

    //Ve quién sigue sin sacarlo. Con ">" estricto, en empate gana el más cercano al frente.
    public Cliente verSiguiente() {
        Cliente prioritario = frente;
        Cliente actual = (frente == null) ? null : frente.getSiguiente();
        while (actual != null) {
            if (actual.getPrioridad() > prioritario.getPrioridad()) {
                prioritario = actual;
            }
            actual = actual.getSiguiente();
        }
        return prioritario;
    }

    //Saca al cliente que toca atender; null si está vacía.
    public Cliente atender() {
        Cliente atendido = verSiguiente();
        if (atendido == null) {
            return null;
        }
        if (atendido == frente) {
            frente = frente.getSiguiente();
            if (frente == null) {
                fin = null;
            }
        } else {
            Cliente anterior = frente;
            while (anterior.getSiguiente() != atendido) {
                anterior = anterior.getSiguiente();
            }
            anterior.setSiguiente(atendido.getSiguiente());
            if (atendido == fin) {
                fin = anterior;
            }
        }
        atendido.setSiguiente(null);
        tamano--;
        return atendido;
    }

    //Muestra la cola e indica quién sigue.
    public void mostrarCola() {
        if (frente == null) {
            System.out.println("No hay clientes en espera.");
            return;
        }
        Cliente proximo = verSiguiente();
        Cliente actual = frente;
        int posicion = 1;
        System.out.println("Clientes en espera (del frente al final):");
        while (actual != null) {
            String marca = (actual == proximo) ? "  <-- siguiente en ser atendido" : "";
            System.out.println("  " + posicion + ". " + actual + marca);
            actual = actual.getSiguiente();
            posicion++;
        }
    }
}
