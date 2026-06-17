public class Moto implements Alquilable {

    private String cilindrada;
    private double precioBasePorDia;

    public Moto(String cilindrada, double precioBasePorDia) {
        this.cilindrada = cilindrada;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {

        double total = precioBasePorDia * dias;

        if (dias > 5) {
            total = total * 0.90; // descuento del 10%
        }

        return total;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Moto cilindrada: " + cilindrada + " (Aplica 10% desc. > 5 días)");
    }
}
