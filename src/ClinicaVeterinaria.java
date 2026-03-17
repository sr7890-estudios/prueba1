public class ClinicaVeterinaria {

   private String nombreClinica;
    private Mascota [] pacientes;
    private int cantidadPacientes = 0;

    public ClinicaVeterinaria(String nombreClinica, int capacidad) {
        this.nombreClinica = nombreClinica;
        pacientes = new Mascota[capacidad];
    }

    public void registrarPaciente(Mascota m) {

        if (cantidadPacientes < pacientes.length) {

            pacientes[cantidadPacientes] = m;
            cantidadPacientes++;

            System.out.println("Mascota registrada: " + m.getNombre());

        } else {

            System.out.println("La clínica está llena");

        }
    }

    public void realizarRondaMedica() {

        for (int i = 0; i < cantidadPacientes; i++) {

            if (!pacientes[i].isAtendida()) {

                pacientes[i].RecibirTratamiento();

            } else {

                System.out.println(pacientes[i].getNombre() + " ya fue atendida");

            }

        }
    }
}