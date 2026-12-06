import java.time.LocalDate;
import java.util.ArrayList;


public class Producto {
    //Atributos.
    private String nombre;
    private double precio;
    private String categoria;
    //Null si no vence.
    private LocalDate fechaVencimiento;
    private int cantidad;
    //Rutas de las imágenes.
    private final ArrayList<String> listaImagenes;
    //Siguiente en el carrito (lista).
    private Producto siguiente;
    //Hijos en el árbol del inventario.
    private Producto izquierdo;
    private Producto derecho;

    //Constructor.
    public Producto(String nombre, double precio, String categoria,
                    LocalDate fechaVencimiento, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.fechaVencimiento = fechaVencimiento;
        this.cantidad = cantidad;
        this.listaImagenes = new ArrayList<>();
        this.siguiente = null;
        this.izquierdo = null;
        this.derecho = null;
    }

    //Getters.
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public ArrayList<String> getListaImagenes() {
        return listaImagenes;
    }

    public Producto getSiguiente() {
        return siguiente;
    }

    public Producto getIzquierdo() {
        return izquierdo;
    }

    public Producto getDerecho() {
        return derecho;
    }

    //Setters.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setSiguiente(Producto siguiente) {
        this.siguiente = siguiente;
    }

    public void setIzquierdo(Producto izquierdo) {
        this.izquierdo = izquierdo;
    }

    public void setDerecho(Producto derecho) {
        this.derecho = derecho;
    }

    //Agrega una imagen.
    public void agregarImagen(String ruta) {
        listaImagenes.add(ruta);
    }

    //Precio por cantidad.
    public double calcularCostoTotal() {
        return precio * cantidad;
    }

    //Revisa si ya venció (sin fecha nunca vence).
    public boolean estaVencido() {
        return fechaVencimiento != null && fechaVencimiento.isBefore(LocalDate.now());
    }

    //Copia del producto para el carrito.
    public Producto copiarParaCarrito(int cantidadComprada) {
        Producto copia = new Producto(nombre, precio, categoria, fechaVencimiento, cantidadComprada);
        copia.listaImagenes.addAll(listaImagenes);
        return copia;
    }

    @Override
    //Datos del producto en una línea.
    public String toString() {
        String vencimiento = (fechaVencimiento == null) ? "No aplica" : fechaVencimiento.toString();
        String imagenes = listaImagenes.isEmpty() ? "Sin imágenes" : listaImagenes.toString();
        return "Producto: " + nombre
                + " | Precio: " + String.format("%.2f", precio)
                + " | Categoría: " + categoria
                + " | Vencimiento: " + vencimiento
                + " | Cantidad: " + cantidad
                + " | Imágenes: " + imagenes;
    }
}
