public class AutoElectrico implements Alquilable, Cargable {

    private String modelo;
    private double precioBasePorDia;

    public AutoElectrico(String modelo, double precioBasePorDia) {
        this.modelo = modelo;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        return (precioBasePorDia * dias) + 200;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Auto Eléctrico: " + modelo + " (Incluye seguro de batería)");
    }

    @Override
    public void cargarBateria() {
        System.out.println(
                "Conectando el " + modelo
                + " a la estación de carga rápida... ¡Batería al 100%!");
    }
}