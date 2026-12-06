
public class ArbolProductos {
    private Producto raiz;
    private int cantidadProductos;

    //Constructor.
    public ArbolProductos() {
        this.raiz = null;
        this.cantidadProductos = 0;
    }

    //Revisa si el árbol está vacío.
    public boolean estaVacio() {
        return raiz == null;
    }

    //Cantidad de productos.
    public int getCantidadProductos() {
        return cantidadProductos;
    }

    //Compara nombres sin importar mayúsculas.
    private static int compararLlaves(String nombre1, String nombre2) {
        return nombre1.compareToIgnoreCase(nombre2);
    }

    //Inserta un producto; false si ya existe.
    public boolean insertar(Producto nuevoProducto) {
        if (buscar(nuevoProducto.getNombre()) != null) {
            return false;
        }
        nuevoProducto.setIzquierdo(null);
        nuevoProducto.setDerecho(null);
        raiz = insertarRecursivo(raiz, nuevoProducto);
        cantidadProductos++;
        return true;
    }

    //Baja por el árbol hasta encontrar dónde va el nodo.
    private Producto insertarRecursivo(Producto actual, Producto nuevoProducto) {
        if (actual == null) {
            return nuevoProducto;
        }
        if (compararLlaves(nuevoProducto.getNombre(), actual.getNombre()) < 0) {
            actual.setIzquierdo(insertarRecursivo(actual.getIzquierdo(), nuevoProducto));
        } else {
            actual.setDerecho(insertarRecursivo(actual.getDerecho(), nuevoProducto));
        }
        return actual;
    }

    //Busca un producto por nombre; null si no está.
    public Producto buscar(String nombreBuscar) {
        Producto actual = raiz;
        while (actual != null) {
            int comparacion = compararLlaves(nombreBuscar, actual.getNombre());
            if (comparacion == 0) {
                return actual;
            }
            actual = (comparacion < 0) ? actual.getIzquierdo() : actual.getDerecho();
        }
        return null;
    }

    //Elimina por nombre y lo retorna; null si no existe.
    public Producto eliminar(String nombreEliminar) {
        Producto encontrado = buscar(nombreEliminar);
        if (encontrado == null) {
            return null;
        }
        raiz = eliminarRecursivo(raiz, nombreEliminar);
        encontrado.setIzquierdo(null);
        encontrado.setDerecho(null);
        cantidadProductos--;
        return encontrado;
    }

    //Quita un nodo y retorna la nueva raíz. Si tiene dos hijos usa el sucesor inorden.
    private Producto eliminarRecursivo(Producto actual, String nombreEliminar) {
        if (actual == null) {
            return null;
        }
        int comparacion = compararLlaves(nombreEliminar, actual.getNombre());
        if (comparacion < 0) {
            actual.setIzquierdo(eliminarRecursivo(actual.getIzquierdo(), nombreEliminar));
            return actual;
        }
        if (comparacion > 0) {
            actual.setDerecho(eliminarRecursivo(actual.getDerecho(), nombreEliminar));
            return actual;
        }
        if (actual.getIzquierdo() == null) {
            return actual.getDerecho();
        }
        if (actual.getDerecho() == null) {
            return actual.getIzquierdo();
        }
        //Se mueve el nodo sucesor, no se copian los datos.
        Producto sucesor = buscarMinimo(actual.getDerecho());
        sucesor.setDerecho(eliminarMinimo(actual.getDerecho()));
        sucesor.setIzquierdo(actual.getIzquierdo());
        return sucesor;
    }

    //El nodo más a la izquierda es el menor.
    private Producto buscarMinimo(Producto actual) {
        while (actual.getIzquierdo() != null) {
            actual = actual.getIzquierdo();
        }
        return actual;
    }

    //Quita el menor del subárbol.
    private Producto eliminarMinimo(Producto actual) {
        if (actual.getIzquierdo() == null) {
            return actual.getDerecho();
        }
        actual.setIzquierdo(eliminarMinimo(actual.getIzquierdo()));
        return actual;
    }

    //Altura del árbol (vacío = 0).
    public int calcularAltura() {
        return calcularAlturaRecursivo(raiz);
    }

    private int calcularAlturaRecursivo(Producto actual) {
        if (actual == null) {
            return 0;
        }
        return 1 + Math.max(calcularAlturaRecursivo(actual.getIzquierdo()),
                calcularAlturaRecursivo(actual.getDerecho()));
    }

    //Muestra el inventario en orden alfabético (inorden).
    public void mostrarInOrden() {
        if (raiz == null) {
            System.out.println("El inventario se encuentra vacío.");
            return;
        }
        System.out.printf("  %-22s %-14s %12s %10s  %s%n", "Producto", "Categoría", "Precio", "Existencia", "Estado");
        mostrarInOrdenRecursivo(raiz);
        System.out.println("  Productos registrados: " + cantidadProductos + " | Altura del árbol: " + calcularAltura());
    }

    //Inorden: izquierdo, actual, derecho.
    private void mostrarInOrdenRecursivo(Producto actual) {
        if (actual == null) {
            return;
        }
        mostrarInOrdenRecursivo(actual.getIzquierdo());
        System.out.printf("  %-22s %-14s %12.2f %10d  %s%n",
                recortar(actual.getNombre(), 22),
                recortar(actual.getCategoria(), 14),
                actual.getPrecio(),
                actual.getCantidad(),
                describirEstado(actual));
        mostrarInOrdenRecursivo(actual.getDerecho());
    }

    //Dice si se puede vender, si está agotado o vencido.
    private static String describirEstado(Producto producto) {
        if (producto.estaVencido()) {
            return "Vencido";
        }
        return (producto.getCantidad() == 0) ? "Agotado" : "Disponible";
    }

    //Corta el texto largo para que no desalinee.
    private static String recortar(String texto, int maximo) {
        return texto.length() <= maximo ? texto : texto.substring(0, maximo - 3) + "...";
    }
}
