public class Perro extends Animal implements Vacunable, Asegurable {

    private String raza;
    private int vacunasAplicadas;

    public Perro(String nombre, int edad, String nombreDelDueno, String raza) {
        super(nombre, edad, nombreDelDueno);
        this.raza = raza;
        this.vacunasAplicadas = 0;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000 + (3000 * edad);
    }

    @Override
    public void registrarVacuna(String nombre) {
        vacunasAplicadas++;
        System.out.println("Vacuna para " + this.nombre + ": " + nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        return vacunasAplicadas;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 80000 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POLIZa-PERRO-" + nombre.toUpperCase();
    }
}