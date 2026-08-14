public class Main {

    public static void main(String[] args) {

        Animal[] animales = {
                new Perro("Kira", 3, "Nataly", "criollo"),
                new Gato("Nube", 02, "Nataly", false),
                new Ave("Pedrito", 1, "Nataly", 500)
        };

        for (Animal animal : animales) {
            animal.imprimirFicha();
        }


        // 2. Vacunación
        Perro perro = new Perro(
                "Luna",
                3,
                "Carlos",
                "Labrador"
        );

        Gato gato = new Gato(
                "Michi",
                2,
                "Ana",
                true
        );

        perro.registrarVacuna("Rabia");
        perro.registrarVacuna("Parvovirus");

        gato.registrarVacuna("Rabia");

        System.out.println("Vacunas de Luna: "
                + perro.getVacunasAplicadas());

        System.out.println("Vacunas de Michi: "
                + gato.getVacunasAplicadas());


        // 3. Clínica
        Clinica clinica = new Clinica(
                "VetCare",
                "Calle 10 # 20-30"
        );


        // 4. Arreglo polimórfico Asegurable
        Asegurable[] asegurables = {
                perro,
                gato,
                clinica
        };

        System.out.println("\n=== SEGUROS ===");

        for (Asegurable asegurado : asegurables) {

            System.out.println(
                    "Póliza: "
                            + asegurado.obtenerNumeroPoliza()
            );

            System.out.println(
                    "Prima: $"
                            + asegurado.calcularPrimaSeguro()
            );

            System.out.println();
        }
    }
}