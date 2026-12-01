public class Bebida extends Producto {
    private String tamaño;

    public Bebida(String nombre, double precio, String tamaño) {
        super(nombre, precio);
        this.tamaño = tamaño;
    }

    public String getTamaño() { return tamaño; }

    @Override
    public String getTipo() {
        return "Bebida";
    }

    @Override
    public String toString() {
        return "Bebida: " + nombre + " - $" + precio + " (" + tamaño + ")";
    }
}