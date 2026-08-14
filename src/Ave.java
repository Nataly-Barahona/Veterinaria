public class Ave extends Animal  {
    double pesoGramos;

    public Ave(String nombre, int edad, String nombreDelDueno, double pesoGramos) {
        super(nombre, edad, nombreDelDueno);
        this.pesoGramos = pesoGramos;
    }
    @Override
    public double calcularCostoConsulta() {
        return 28000 + (100 * pesoGramos);
    }
}
