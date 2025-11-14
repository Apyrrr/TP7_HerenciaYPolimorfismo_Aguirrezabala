package app;

import k1_vehiculos.Auto;
import k1_vehiculos.Vehiculo;
import k2_figuras.Circulo;
import k2_figuras.Figura;
import k2_figuras.Rectangulo;
import k3_empleados.Empleado;
import k3_empleados.EmpleadoPlanta;
import k3_empleados.EmpleadoTemporal;
import k4_animales.Animal;
import k4_animales.Gato;
import k4_animales.Perro;
import k4_animales.Vaca;

public class LauncherTP7 {

    public static void main(String[] args) {

        // ================== KATA 1: VEHÍCULOS ==================
        System.out.println("===== KATA 1: VEHÍCULOS =====");
        Vehiculo miAuto = new Auto("Ford", "Fiesta", 4); // upcasting
        miAuto.mostrarInfo(); // llamada polimórfica

        // ================== KATA 2: FIGURAS ====================
        System.out.println("\n===== KATA 2: FIGURAS =====");
        Figura[] figuras = new Figura[3];
        figuras[0] = new Circulo(2.0);
        figuras[1] = new Rectangulo(3.0, 4.0);
        figuras[2] = new Circulo(5.0);

        for (Figura f : figuras) {
            System.out.println(f.getNombre() + " - Área: " + f.calcularArea());
        }

        // ================== KATA 3: EMPLEADOS ==================
        System.out.println("\n===== KATA 3: EMPLEADOS =====");
        Empleado[] empleados = new Empleado[3];
        empleados[0] = new EmpleadoPlanta("Ana", 200000, 50000);
        empleados[1] = new EmpleadoTemporal("Juan", 80, 1500);
        empleados[2] = new EmpleadoPlanta("Lucía", 220000, 60000);

        for (Empleado e : empleados) {
            double sueldo = e.calcularSueldo(); // polimorfismo
            System.out.print(e.getNombre() + " cobra $" + sueldo);

            if (e instanceof EmpleadoPlanta) {
                System.out.println(" (Empleado de planta)");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println(" (Empleado temporal)");
            } else {
                System.out.println();
            }
        }

        // ================== KATA 4: ANIMALES ===================
        System.out.println("\n===== KATA 4: ANIMALES =====");
        Animal[] animales = new Animal[3];
        animales[0] = new Perro("Firulais");
        animales[1] = new Gato("Michi");
        animales[2] = new Vaca("Lola");

        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido(); // polimorfismo
        }
    }
}
