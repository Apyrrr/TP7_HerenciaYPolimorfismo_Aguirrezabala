package k1_vehiculos;

public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo); // uso de super para inicializar la superclase
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto - Marca: " + marca +
                           ", Modelo: " + modelo +
                           ", Puertas: " + cantidadPuertas);
    }
}
