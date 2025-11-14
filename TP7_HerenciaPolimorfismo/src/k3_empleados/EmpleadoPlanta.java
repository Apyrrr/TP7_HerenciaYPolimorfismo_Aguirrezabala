package k3_empleados;

public class EmpleadoPlanta extends Empleado {
    private double sueldoBase;
    private double adicionales;

    public EmpleadoPlanta(String nombre, double sueldoBase, double adicionales) {
        super(nombre);
        this.sueldoBase = sueldoBase;
        this.adicionales = adicionales;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + adicionales;
    }
}
