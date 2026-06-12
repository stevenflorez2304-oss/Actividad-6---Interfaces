public class Auto implements Alquilable {
    String modelo;
    double precioBaseporDia;

    public Auto(String modelo, double precioBasePorDia){
        this.modelo = modelo;
        this.precioBaseporDia = precioBasePorDia;
    }


    @Override
    public double calcularPrecioAlquiler(int dias) {
        return precioBaseporDia * dias;
    }

    @Override
    public void mostrarDetalles(){
        System.out.println("Auto:" + modelo);
    }

    

}
