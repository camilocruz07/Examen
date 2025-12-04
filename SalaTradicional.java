public class SalaTradicional extends Reserva {

    private int DuracionMin;

    
    public SalaTradicional(String Codigo, String NombrePelicula, double CostoBase, int DuracionMin) {
        super(Codigo, NombrePelicula, CostoBase);
        this.DuracionMin = DuracionMin;
    }

    public int getDuracionMin() {
        return DuracionMin;
    }

    public void setDuracionMin(int DuracionMin) {
        this.DuracionMin = DuracionMin;
    }

    @Override
    public String ObtenerDetalles() {
        super.ObtenerDetalles();
        return ObtenerDetalles() + DuracionMin;
    }

    
}