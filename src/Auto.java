public class Auto implements Alquilable {

    private String modelo;
    private double precioBasePorDia;

    public Auto(String modelo, double precioBasePorDia) {
        this.modelo = modelo;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        return precioBasePorDia * dias;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Auto: " + modelo);
    }
}
