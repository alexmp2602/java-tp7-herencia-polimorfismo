abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();
}

class Circulo extends Figura {
    private final double radio;

    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }
}

class Rectangulo extends Figura {
    private final double ancho;
    private final double alto;

    public Rectangulo(String nombre, double ancho, double alto) {
        super(nombre);
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }
}

public class MainFiguras {
    public static void main(String[] args) {
        Figura[] figuras = {
            new Circulo("Círculo", 5),
            new Rectangulo("Rectángulo", 4, 6)
        };

        for (Figura f : figuras) {
            System.out.println(f.nombre + " → Área: " + f.calcularArea());
        }
    }
}