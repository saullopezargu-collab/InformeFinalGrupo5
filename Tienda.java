import java.time.LocalDate;

public class Tienda {
    //Atributos.
    private String nombre;
    private final ArbolProductos inventario;
    private final ColaClientes colaClientes;
    //Mapa de entregas y ubicación de la tienda.
    private final Grafo grafo;
    private final Ubicacion ubicacion;
    private int consecutivoFacturas;
    private double totalVendido;

    //Constructor: crea la tienda con el mapa básico cargado.
    public Tienda(String nombre) {
        this.nombre = nombre;
        this.inventario = new ArbolProductos();
        this.grafo = new Grafo();
        this.colaClientes = new ColaClientes(grafo);
        this.ubicacion = new Ubicacion("Tienda Central");
        this.consecutivoFacturas = 0;
        this.totalVendido = 0;
        cargarMapaInicial();
    }

    //Mapa inicial para poder usar el programa de una vez (km).
    private void cargarMapaInicial() {
        grafo.insertarVertice(ubicacion);
        String[] lugares = {"Escazú", "Santa Ana", "Curridabat", "Cartago", "Tibás", "Heredia", "Alajuela", "Desamparados"};
        for (int i = 0; i < lugares.length; i++) {
            grafo.insertarVertice(new Ubicacion(lugares[i]));
        }
        insertarRuta("Tienda Central", "Escazú", 7);
        insertarRuta("Tienda Central", "Curridabat", 6);
        insertarRuta("Tienda Central", "Tibás", 5);
        insertarRuta("Tienda Central", "Desamparados", 8);
        insertarRuta("Escazú", "Santa Ana", 6);
        insertarRuta("Curridabat", "Cartago", 18);
        insertarRuta("Desamparados", "Cartago", 20);
        insertarRuta("Tibás", "Heredia", 9);
        insertarRuta("Heredia", "Alajuela", 12);
        insertarRuta("Santa Ana", "Alajuela", 22);
    }

    //Getters y setters.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArbolProductos getInventario() {
        return inventario;
    }

    public ColaClientes getColaClientes() {
        return colaClientes;
    }

    public Grafo getGrafo() {
        return grafo;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public int getFacturasEmitidas() {
        return consecutivoFacturas;
    }

    public double getTotalVendido() {
        return totalVendido;
    }

    // ===================== Inventario =====================

    //Inserta en el inventario; false si ya existe.
    public boolean agregarProducto(Producto producto) {
        return inventario.insertar(producto);
    }

    //Busca en el inventario; null si no está.
    public Producto buscarProducto(String nombreProducto) {
        return inventario.buscar(nombreProducto);
    }

    //Elimina del inventario; los carritos tienen copias, no les afecta.
    public Producto eliminarProducto(String nombreProducto) {
        return inventario.eliminar(nombreProducto);
    }

    //Suma unidades; false si el producto no existe.
    public boolean reabastecerProducto(String nombreProducto, int cantidad) {
        Producto producto = inventario.buscar(nombreProducto);
        if (producto == null) {
            return false;
        }
        producto.setCantidad(producto.getCantidad() + cantidad);
        return true;
    }

    //Muestra el inventario.
    public void mostrarInventario() {
        inventario.mostrarInOrden();
    }

    // ===================== Carrito =====================

    //Pasa unidades al carrito y las descuenta del inventario. Error si no se puede.
    public void agregarAlCarrito(Cliente cliente, String nombreProducto, int cantidad) {
        Producto producto = inventario.buscar(nombreProducto);
        if (producto == null) {
            throw new IllegalArgumentException("El producto '" + nombreProducto + "' no existe en el inventario.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (producto.estaVencido()) {
            throw new IllegalArgumentException("El producto '" + producto.getNombre() + "' está vencido y no se puede vender.");
        }
        if (cantidad > producto.getCantidad()) {
            throw new IllegalArgumentException("Existencia insuficiente de '" + producto.getNombre()
                    + "'. Disponible: " + producto.getCantidad() + ".");
        }
        producto.setCantidad(producto.getCantidad() - cantidad);
        cliente.agregarAlCarrito(producto, cantidad);
    }

    //Quita del carrito y devuelve las unidades al inventario.
    public Producto quitarDelCarrito(Cliente cliente, String nombreProducto) {
        Producto quitado = cliente.quitarDelCarrito(nombreProducto);
        if (quitado != null) {
            devolverAlInventario(quitado);
        }
        return quitado;
    }

    //Vacía el carrito y devuelve todo al inventario.
    public void cancelarCarrito(Cliente cliente) {
        ListaProductos carrito = cliente.getCarrito();
        while (!carrito.estaVacia()) {
            Producto quitado = carrito.eliminarProducto(carrito.getPrimero().getNombre());
            devolverAlInventario(quitado);
        }
    }

    //Devuelve unidades al inventario.
    private void devolverAlInventario(Producto productoCarrito) {
        Producto enInventario = inventario.buscar(productoCarrito.getNombre());
        if (enInventario != null) {
            enInventario.setCantidad(enInventario.getCantidad() + productoCarrito.getCantidad());
        }
    }

    // ===================== Mapa de entregas =====================

    //Inserta una ubicación; false si ya existe.
    public boolean insertarUbicacion(String nombreUbicacion) {
        return grafo.insertarVertice(new Ubicacion(nombreUbicacion));
    }

    //Inserta una ruta; false si no es válida o ya existe.
    public boolean insertarRuta(String origen, String destino, double distancia) {
        return grafo.insertarArista(grafo.buscarVertice(origen), grafo.buscarVertice(destino), distancia);
    }

    //Muestra el mapa.
    public void mostrarMapa() {
        grafo.mostrarMapa();
    }

    //Busca una ubicación; null si no existe.
    public Ubicacion buscarUbicacion(String nombreUbicacion) {
        return grafo.buscarVertice(nombreUbicacion);
    }

    //Camino más corto desde la tienda; null si está desconectada.
    public Camino calcularCamino(Ubicacion destino) {
        return grafo.caminoMasCorto(ubicacion, destino);
    }

    // ===================== Cola de clientes =====================

    //Mete al cliente en la cola; false si el carrito está vacío.
    public boolean registrarCliente(Cliente cliente) {
        if (cliente.getCarrito().estaVacia()) {
            return false;
        }
        colaClientes.encolar(cliente);
        return true;
    }

    //Revisa si hay clientes esperando.
    public boolean hayClientesEnEspera() {
        return !colaClientes.estaVacia();
    }

    //Muestra la cola.
    public void mostrarColaClientes() {
        colaClientes.mostrarCola();
    }

    //Atiende al de mayor prioridad e imprime su factura con el camino. Si está desconectado lanza error y sigue en la cola.
    public Cliente atenderSiguienteCliente() {
        Cliente siguiente = colaClientes.verSiguiente();
        if (siguiente == null) {
            return null;
        }
        Camino camino = calcularCamino(siguiente.getUbicacion());
        if (camino == null) {
            throw new IllegalStateException("No se puede atender a " + siguiente.getNombre()
                    + ": su ubicación '" + siguiente.getUbicacion().getNombre()
                    + "' está desconectada del resto del mapa. Agregue rutas con la opción 12.");
        }
        Cliente atendido = colaClientes.atender();
        consecutivoFacturas++;
        totalVendido += atendido.calcularTotalCarrito();
        imprimirFactura(atendido, consecutivoFacturas, camino);
        return atendido;
    }

    //Imprime la factura con el carrito, el total y el camino de entrega.
    private void imprimirFactura(Cliente cliente, int numeroFactura, Camino camino) {
        String linea = "  ==============================================================";
        System.out.println(linea);
        System.out.println("  " + nombre.toUpperCase() + " - FACTURA No. " + String.format("%05d", numeroFactura));
        System.out.println("  Fecha: " + LocalDate.now());
        System.out.println("  Cliente: " + cliente.getNombre() + " | ID: " + cliente.getIdentificacion());
        System.out.println("  Tipo de cliente: " + cliente.getTipoCliente() + " (prioridad " + cliente.getPrioridad() + ")");
        System.out.println(linea);
        cliente.getCarrito().mostrarDetalleCostos();
        System.out.println(linea);
        System.out.printf("  %-44s %14.2f%n", "COSTO TOTAL ACUMULADO:", cliente.calcularTotalCarrito());
        System.out.println(linea);
        System.out.println("  Ubicación del cliente: " + cliente.getUbicacion().getNombre());
        System.out.println("  Camino de entrega más corto: " + camino);
        System.out.println("  Distancia total: " + String.format("%.1f", camino.getDistancia()) + " km");
        System.out.println(linea);
        System.out.println("  ¡Gracias por su compra!");
    }
}
