public class Sala3D extends Reserva {

    private double ValorLentes;

    public Sala3D(String Codigo, String NombrePelicula, double CostoBase, double ValorLentes) {
        super(Codigo, NombrePelicula, CostoBase);
        this.ValorLentes = ValorLentes;
    }

    public double getValorLentes() {
        return ValorLentes;
    }

    public void setValorLentes(double valorLentes) {
        this.ValorLentes = valorLentes;
    }

    @Override
    public String ObtenerDetalles() {
        super.ObtenerDetalles();
        return ObtenerDetalles() + ValorLentes;
    }
}