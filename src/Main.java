public class Main {

    public static void main(String[] args) {

        ClinicaVeterinaria clinica = new ClinicaVeterinaria("Veterinaria Patitas", 3);

        Mascota m1 = new Mascota("Firulais", "Perro");
        Mascota m2 = new Mascota("Michi", "Gato");
        Mascota m3 = new Mascota("mickey", "raton");
        Mascota m4 = new Mascota("tomas", "tren");
        clinica.registrarPaciente(m1);
        clinica.registrarPaciente(m2);
        clinica.registrarPaciente(m3);
        clinica.registrarPaciente(m4);

        clinica.realizarRondaMedica();

    }
}