package santuario.seres.animal.mascotas;

public class Perro extends Mascota {
    private int nivelDeEnergia;     // 0-100
    private boolean esLazarillo;

    public Perro(String edad, String nombre, int nivelDeEnergia, boolean esLazarillo) {
        super(edad, nombre);
        this.nivelDeEnergia = nivelDeEnergia;
        this.esLazarillo = esLazarillo;
    }

    public void traerObjeto(String objeto) {
        if (nivelDeEnergia >= 10) {
            System.out.println(getNombre() + " trae el objeto: " + objeto);
            nivelDeEnergia -= 10;
        } else {
            System.out.println(getNombre() + " está cansado y no puede traer el objeto.");
        }
    }


@Override
    public void hacerSonido() {
        System.out.println(getNombre() + " ladra: ¡Guau!");
    }

    @Override
    public String toString() {
        return super.toString() +
               " Perro{nivelDeEnergia=" + nivelDeEnergia +
               ", esLazarillo=" + esLazarillo + "}";
    }
}
