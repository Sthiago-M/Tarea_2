package santuario.seres.planta;


public class Cactus extends Planta {
    private double cantidadDeEspinas;
    private double capacidadAlmacenamientoAgua; // litros aprox.

    public Cactus(boolean tieneClorofila, double cantidadDeEspinas, double capacidadAlmacenamientoAgua) {
        super(tieneClorofila);
        this.cantidadDeEspinas = cantidadDeEspinas;
        this.capacidadAlmacenamientoAgua = capacidadAlmacenamientoAgua;
    }

    public void retraerEspinas() {
        System.out.println("Cactus retrae (protege) sus espinas.");
    }

    public void desplegarEspinas() {
        System.out.println("Cactus despliega sus espinas como defensa.");
    }

    @Override
    public String toString() {
        return super.toString() +
               " Cactus{espinas=" + cantidadDeEspinas +
               ", capacidadAgua=" + capacidadAlmacenamientoAgua + "L}";
    }
}

