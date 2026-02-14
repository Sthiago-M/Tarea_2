package santuario.seres.planta;


public class Girasol extends Planta {
    private double diametroFlor;

    public Girasol(boolean tieneClorofila, double diametroFlor) {
        super(tieneClorofila);
        this.diametroFlor = diametroFlor;
    }

    public void producirSemillas() {
        System.out.println("Girasol produce semillas.");
    }

    public void buscarSol() {
        System.out.println("Girasol realiza heliotropismo (sigue al Sol).");
    }

    @Override
    public void reproducirse() {
        producirSemillas();
    }

    @Override
    public String toString() {
        return super.toString() + " Girasol{diametroFlor=" + diametroFlor + " cm}";
    }
}

