public interface Alquilable {

    double calcularPrecioAlquiler(int dias);

    default void mostrarDetalles() {
        System.out.println("Procesando cotización de vehículo...");
    }
}
