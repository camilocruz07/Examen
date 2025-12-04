public class Reserva {
    private String Codigo;
    private String NombrePelicula;
    private Double CostoBase;

    public Reserva(String codigo, String pelicula, Double CostoBase){
        this.Codigo= Codigo;
        this.NombrePelicula= NombrePelicula;
        this.CostoBase=CostoBase;
    }


        public String ObtenerDetalles(){
        System.out.println ("Codigo: " + Codigo + " Pelicula:" + NombrePelicula + "CostoBase:" + CostoBase);
        return ObtenerDetalles();
    }


    // metodo get 
    public String getCodigo(){
        return Codigo;

    }

   
    

    // -------------------------------------

    // metodo get 
    public String getNombrePelicula(){
        return NombrePelicula;
    }
    
    // metodo set
    public void setNombrePelicula(String NombrePelicula){
        this.NombrePelicula=NombrePelicula;
    }
    
    // ----------------------------------------

    // metodo get

    public Double CostoBase(){
        return CostoBase;
    }

    // metodo set

    public void Setprecio(Double CostoBase){
        this.CostoBase=CostoBase;
    }




}
