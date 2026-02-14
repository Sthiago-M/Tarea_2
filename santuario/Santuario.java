package santuario;

import santuario.seres.Ser_vivo;
import java.util.ArrayList;
import java.util.List;

public class Santuario {
    private final List<Ser_vivo> seres;

    public Santuario() {
        this.seres = new ArrayList<>();
    }

    public void agregarSerVivo(Ser_vivo ser) {
        if (ser != null) {
            seres.add(ser);
            System.out.println("Agregado: " + ser.getClass().getSimpleName());
        }
    }

    public void respirarTodos() {
        System.out.println("\n--- Todos respiran ---");
        for (Ser_vivo s : seres) s.respirar();
    }

    public void alimentarTodos() {
        System.out.println("\n--- Todos comen ---");
        for (Ser_vivo s : seres) s.comer();
    }

    public void reproducirTodos() {
        System.out.println("\n--- Todos se reproducen ---");
        for (Ser_vivo s : seres) s.reproducirse();
    }

    public void listarSeres() {
        System.out.println("\n--- Seres en el santuario ---");
        for (Ser_vivo s : seres) System.out.println(" • " + s);
    }

    public List<Ser_vivo> getSeres() {
        return new ArrayList<>(seres); // copia defensiva
    }
}
