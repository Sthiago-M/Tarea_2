package santuario.seres.animal.mascotas;

public class Zorro extends Mascota {
    private String tipoPelaje;

    public Zorro(String edad, String nombre, String tipoPelaje) {
        super(edad, nombre);
        this.tipoPelaje = tipoPelaje;
    }

    public void excavarMadriguera() {
        System.out.println(getNombre() + " excava una madriguera.");
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " emite un chillido característico.");
    }

    @Override
    public String toString() {
        return super.toString() + " Zorro{tipoPelaje='" + tipoPelaje + "'}";
    }
}

