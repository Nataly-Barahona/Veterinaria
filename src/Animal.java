public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String nombreDelDueno;

    public Animal(String nombre, int edad, String nombreDelDueno) {
        this.nombre = nombre;
        this.edad = edad;
        this.nombreDelDueno = nombreDelDueno;
    }

    public abstract double calcularCostoConsulta();

    public void imprimirFicha() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Dueño: " + nombreDelDueno);
        System.out.println("Costo consulta: $" + calcularCostoConsulta());
    }
}
