//Nodo de la ColaClientes: guarda los datos del cliente, su carrito y el siguiente.
public class Cliente {
    //Prioridades: mayor número se atiende primero.
    public static final int PRIORIDAD_BASICO = 1;
    public static final int PRIORIDAD_AFILIADO = 2;
    public static final int PRIORIDAD_PREMIUM = 3;

    //Atributos.
    private String nombre;
    private String identificacion;
    private int prioridad;
    //Ubicación del cliente en el mapa.
    private Ubicacion ubicacion;
    //Carrito con copias de los productos.
    private final ListaProductos carrito;
    private Cliente siguiente;

    //Constructor.
    public Cliente(String nombre, String identificacion, int prioridad, Ubicacion ubicacion) {
        validarPrioridad(prioridad);
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.prioridad = prioridad;
        this.ubicacion = ubicacion;
        this.carrito = new ListaProductos();
        this.siguiente = null;
    }

    //Error si la prioridad no es de 1 a 3.
    private static void validarPrioridad(int prioridad) {
        if (prioridad < PRIORIDAD_BASICO || prioridad > PRIORIDAD_PREMIUM) {
            throw new IllegalArgumentException("La prioridad debe estar entre "
                    + PRIORIDAD_BASICO + " y " + PRIORIDAD_PREMIUM + ".");
        }
    }

    //Getters.
    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public ListaProductos getCarrito() {
        return carrito;
    }

    public Cliente getSiguiente() {
        return siguiente;
    }

    //Setters.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public void setPrioridad(int prioridad) {
        validarPrioridad(prioridad);
        this.prioridad = prioridad;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void setSiguiente(Cliente siguiente) {
        this.siguiente = siguiente;
    }

    //Tipo de cliente según la prioridad.
    public String getTipoCliente() {
        switch (prioridad) {
            case PRIORIDAD_PREMIUM:
                return "Premium";
            case PRIORIDAD_AFILIADO:
                return "Afiliado";
            default:
                return "Básico";
        }
    }

    //Agrega al carrito; si ya estaba solo suma la cantidad.
    public void agregarAlCarrito(Producto productoInventario, int cantidad) {
        Producto enCarrito = carrito.buscarProducto(productoInventario.getNombre());
        if (enCarrito != null) {
            enCarrito.setCantidad(enCarrito.getCantidad() + cantidad);
        } else {
            carrito.insertarProductoFinal(productoInventario.copiarParaCarrito(cantidad));
        }
    }

    //Quita del carrito; null si no estaba.
    public Producto quitarDelCarrito(String nombreProducto) {
        return carrito.eliminarProducto(nombreProducto);
    }

    //Total del carrito.
    public double calcularTotalCarrito() {
        return carrito.calcularCostoTotalAcumulado();
    }

    @Override
    //Datos del cliente en una línea.
    public String toString() {
        return nombre + " (ID: " + identificacion + ")"
                + " | Tipo: " + getTipoCliente() + " [" + prioridad + "]"
                + " | Ubicación: " + ubicacion.getNombre()
                + " | Productos en carrito: " + carrito.contarProductos()
                + " | Total: " + String.format("%.2f", calcularTotalCarrito());
    }
}
