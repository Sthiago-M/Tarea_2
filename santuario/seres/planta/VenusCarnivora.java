package santuario.seres.planta;


public class VenusCarnivora extends Planta {
    private int insectosAtrapados;

    public VenusCarnivora(boolean tieneClorofila) {
        super(tieneClorofila);
        this.insectosAtrapados = 0;
    }

    public void cerrarTrampa() {
        insectosAtrapados++;
        System.out.println("Venus cierra la trampa. Insectos atrapados: " + insectosAtrapados);
    }

    public void digerirPresa() {
        if (insectosAtrapados > 0) {
            insectosAtrapados--;
            System.out.println("Venus digiere una presa. Restantes: " + insectosAtrapados);
        } else {
            System.out.println("No hay presas para digerir.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " VenusCarnivora{insectosAtrapados=" + insectosAtrapados

+ "}";
    }
}

