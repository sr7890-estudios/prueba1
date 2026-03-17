public class Mascota {
    private String Nombre;
    private String Especie;
    private boolean Atendida = false;

    public Mascota(String Nombre, String Especie){
        this.Nombre = Nombre;
        this.Especie= Especie;
    }

    public String getNombre() {
        return Nombre;
    }

    public boolean isAtendida(){
        return Atendida;
    }

    public void RecibirTratamiento(){
        Atendida = true;
        System.out.println(Nombre + " fue atendida");
    }
}
