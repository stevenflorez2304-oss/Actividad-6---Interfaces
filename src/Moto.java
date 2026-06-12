public class Moto implements Alquilable {
    String cilindrada;
    double precioBasePorDia;

    public Moto(String cilindrada, double precioBasePorDia) {
        this.cilindrada = cilindrada;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        if (dias > 5){
            return (precioBasePorDia * dias) * 0.90;
        } else {
            return precioBasePorDia * dias;
        }
    }  
    @Override
    public void mostrarDetalles(){
        System.out.println("Moto Cilindrada: " + cilindrada + " (Aplica 10% desc. > 5 dias)");
    }
}