package santuario.seres.planta;

import santuario.seres.Ser_vivo;

public abstract class Planta implements Ser_vivo {
    private boolean tieneClorofila;

    public Planta(boolean tieneClorofila) {
        this.tieneClorofila = tieneClorofila;
    }

    public boolean isTieneClorofila() {
        return tieneClorofila;
    }

    public void setTieneClorofila(boolean tieneClorofila) {
        this.tieneClorofila = tieneClorofila;
    }

    public void hacerFotosintesis() {
        if (tieneClorofila) {
            System.out.println(getClass().getSimpleName() + " realiza fotosíntesis.");
        } else {
            System.out.println(getClass().getSimpleName() + " no puede hacer fotosíntesis.");
        }
    }


 // Implementaciones base (opcionales) de SerVivo
     @Override
     public void respirar() {
         System.out.println(getClass().getSimpleName() + " intercambia gases (CO2/O2).");
     }

     @Override
     public void comer() {
         hacerFotosintesis();
     }

     @Override
     public void reproducirse() {
         System.out.println(getClass().getSimpleName() + " se reproduce por semillas o esporas.");
     }

     @Override
     public String toString() {
         return getClass().getSimpleName() + "{tieneClorofila=" + tieneClorofila + "}";
     }
 }
