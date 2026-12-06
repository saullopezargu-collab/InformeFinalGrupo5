//Lista enlazada de productos. Se usa como carrito de cada Cliente.
public class ListaProductos {
    private Producto primero;

    //Constructor.
    public ListaProductos() {
        this.primero = null;
    }

    //Devuelve el primer nodo.
    public Producto getPrimero() {
        return primero;
    }

    //Revisa si está vacía.
    public boolean estaVacia() {
        return primero == null;
    }

    //Inserta al inicio.
    public void insertarProductoInicio(Producto nuevoProducto) {
        nuevoProducto.setSiguiente(primero);
        primero = nuevoProducto;
    }

    //Inserta al final.
    public void insertarProductoFinal(Producto nuevoProducto) {
        nuevoProducto.setSiguiente(null);
        if (primero == null) {
            primero = nuevoProducto;
            return;
        }
        Producto productoTemp = primero;
        while (productoTemp.getSiguiente() != null) {
            productoTemp = productoTemp.getSiguiente();
        }
        productoTemp.setSiguiente(nuevoProducto);
    }

    //Busca por nombre; null si no está.
    public Producto buscarProducto(String nombreBuscar) {
        Producto productoActual = primero;
        while (productoActual != null
                && !productoActual.getNombre().equalsIgnoreCase(nombreBuscar)) {
            productoActual = productoActual.getSiguiente();
        }
        return productoActual;
    }

    //Elimina por nombre y lo retorna; null si no existe.
    public Producto eliminarProducto(String nombreEliminar) {
        if (primero == null) {
            return null;
        }
        if (primero.getNombre().equalsIgnoreCase(nombreEliminar)) {
            Producto eliminado = primero;
            primero = primero.getSiguiente();
            eliminado.setSiguiente(null);
            return eliminado;
        }
        Producto anterior = primero;
        Producto actual = primero.getSiguiente();
        while (actual != null && !actual.getNombre().equalsIgnoreCase(nombreEliminar)) {
            anterior = actual;
            actual = actual.getSiguiente();
        }
        if (actual != null) {
            anterior.setSiguiente(actual.getSiguiente());
            actual.setSiguiente(null);
        }
        return actual;
    }

    //Cantidad de productos distintos.
    public int contarProductos() {
        int contador = 0;
        Producto productoActual = primero;
        while (productoActual != null) {
            contador++;
            productoActual = productoActual.getSiguiente();
        }
        return contador;
    }

    //Suma el costo total del carrito.
    public double calcularCostoTotalAcumulado() {
        double costoAcumulado = 0;
        Producto productoActual = primero;
        while (productoActual != null) {
            costoAcumulado += productoActual.calcularCostoTotal();
            productoActual = productoActual.getSiguiente();
        }
        return costoAcumulado;
    }

    //Imprime los productos.
    public void mostrarLista() {
        if (primero == null) {
            System.out.println("La lista se encuentra vacía.");
            return;
        }
        Producto productoActual = primero;
        while (productoActual != null) {
            System.out.println(productoActual);
            productoActual = productoActual.getSiguiente();
        }
    }

    //Imprime el detalle de la factura.
    public void mostrarDetalleCostos() {
        if (primero == null) {
            System.out.println("  (sin productos)");
            return;
        }
        System.out.printf("  %-22s %8s %12s %14s%n", "Producto", "Cant.", "Precio", "Subtotal");
        Producto productoActual = primero;
        while (productoActual != null) {
            System.out.printf("  %-22s %8d %12.2f %14.2f%n",
                    recortar(productoActual.getNombre(), 22),
                    productoActual.getCantidad(),
                    productoActual.getPrecio(),
                    productoActual.calcularCostoTotal());
            productoActual = productoActual.getSiguiente();
        }
    }

    //Corta el texto largo para que no desalinee.
    private static String recortar(String texto, int maximo) {
        return texto.length() <= maximo ? texto : texto.substring(0, maximo - 3) + "...";
    }
}
