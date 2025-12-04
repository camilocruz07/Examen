public class Main {

    public static void Main(String[] args) {

        
        GestorReservas gestor = new GestorReservas(4);

        SalaTradicional SalaTradicional1 = new SalaTradicional("T001", "pacman", 18000, 120);
        SalaTradicional SalaTradicional2 = new SalaTradicional("T002", "Matrix", 20000, 140);

        Sala3D Sala3d1 = new Sala3D("D001", "Avatar", 25000, 5000);
        Sala3D Sala3d2 = new Sala3D("D002", "Star Wars", 26000, 6000);

        
        gestor.agregarReserva(SalaTradicional1);
        gestor.agregarReserva(SalaTradicional2);
        gestor.agregarReserva(Sala3d1);
        gestor.agregarReserva(Sala3d2);

        
        double total = 0;

        System.out.println("===== RESERVAS REALIZADAS ");

        for (Reserva r : gestor.getReservas()) {

            if (r != null) {

                System.out.println(r.ObtenerDetalles());


                if (r instanceof Sala3D) {
                    Sala3D aux = (Sala3D) r;
                    total += aux.getCostoBase() + aux.getValorLentes();
                } else {
                    total += r.getCostoBase();
                }
            }
        }

        System.out.println("precio");
        System.out.println("COSTO TOTAL: $" + total);
    }
}