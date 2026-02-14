package santuario.seres.animal.mascotas;

public class Gato extends Mascota {
    private int vidasRestantes;   // típicamente 7 o 9 según cultura :)
    private boolean esCazador;

    public Gato(String edad, String nombre, int vidasRestantes, boolean esCazador) {
        super(edad, nombre);
        this.vidasRestantes = vidasRestantes;
        this.esCazador = esCazador;
    }

    public void ronronear() {
        System.out.println(getNombre() + " está ronroneando.");
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " maúlla: ¡Miau!");
    }

    @Override
    public String toString() {
        return super.toString() +
               " Gato{vidasRestantes=" + vidasRestantes +
               ", esCazador=" + esCazador + "}";
    }
}

