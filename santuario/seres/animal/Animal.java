package santuario.seres.animal;

import santuario.seres.Ser_vivo;

public abstract class Animal implements Ser_vivo {
    private String edad; // según UML. (Podrías usar int en otra versión)

    public Animal(String edad) {
        this.edad = edad;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public abstract void hacerSonido();

    @Override
    public void respirar() {
        System.out.println(getClass().getSimpleName() + " respira oxígeno.");
    }


@Override
    public void comer() {
        System.out.println(getClass().getSimpleName() + " está comiendo.");
    }

    @Override
    public void reproducirse() {
        System.out.println(getClass().getSimpleName() + " se reproduce sexualmente.");
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{edad='" + edad + "'}";
    }
}
