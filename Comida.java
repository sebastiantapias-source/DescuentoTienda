public class Comida extends Producto {
    private boolean esParaLlevar;

    public Comida(String nombre, double precio, boolean esParaLlevar) {
        super(nombre, precio);
        this.esParaLlevar = esParaLlevar;
    }

    public boolean esParaLlevar() { return esParaLlevar; }

    @Override
    public String getTipo() {
        return "Comida";
    }

    @Override
    public String toString() {
        return "Comida: " + nombre + " - $" + precio + 
               (esParaLlevar ? " (Para llevar)" : " (Para consumir aquí)");
    }
}