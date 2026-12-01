public class GestorDescuentos {
    private ReglaDescuento regla;

    public GestorDescuentos(ReglaDescuento regla) {
        this.regla = regla;
    }

    public void setRegla(ReglaDescuento regla) {
        this.regla = regla;
    }

    public double calcular(double montoTotal) {
        return regla.aplicarDescuento(montoTotal);
    }
}