abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularSueldo();
}

class EmpleadoPlanta extends Empleado {
    private final double salarioMensual;

    public EmpleadoPlanta(String nombre, double salarioMensual) {
        super(nombre);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularSueldo() {
        return salarioMensual;
    }
}

class EmpleadoTemporal extends Empleado {
    private final double salarioDiario;
    private final int diasTrabajados;

    public EmpleadoTemporal(String nombre, double salarioDiario, int diasTrabajados) {
        super(nombre);
        this.salarioDiario = salarioDiario;
        this.diasTrabajados = diasTrabajados;
    }

    @Override
    public double calcularSueldo() {
        return salarioDiario * diasTrabajados;
    }
}

public class MainEmpleados {
    public static void main(String[] args) {
        Empleado[] empleados = {
            new EmpleadoPlanta("Lucía", 300000),
            new EmpleadoTemporal("Carlos", 10000, 20)
        };

        for (Empleado e : empleados) {
            System.out.println(e.nombre + " cobra $" + e.calcularSueldo());
            if (e instanceof EmpleadoPlanta)
                System.out.println("→ Es empleado de planta");
            else if (e instanceof EmpleadoTemporal)
                System.out.println("→ Es empleado temporal");
        }
    }
}