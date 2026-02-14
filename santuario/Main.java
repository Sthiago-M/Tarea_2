package santuario;


import santuario.seres.planta.*;
import santuario.seres.animal.mascotas.*;

public class Main {
    public static void main(String[] args) {
        Santuario santuario = new Santuario();

        // Plantas
        Cactus cactus = new Cactus(true, 1500, 2.5);
        Girasol girasol = new Girasol(true, 30.0);
        VenusCarnivora venus = new VenusCarnivora(true);

        // Animales (Mascotas)
        Perro perro = new Perro("adulto", "Max", 80, true);
        Gato gato = new Gato("joven", "Michi", 7, true);
        Zorro zorro = new Zorro("adulto", "Zorri", "Rojo espeso");

        // Agregar al santuario
        santuario.agregarSerVivo(cactus);
        santuario.agregarSerVivo(girasol);
        santuario.agregarSerVivo(venus);
        santuario.agregarSerVivo(perro);
        santuario.agregarSerVivo(gato);
        santuario.agregarSerVivo(zorro);

     // Acciones específicas
             cactus.desplegarEspinas();
             girasol.buscarSol();
             venus.cerrarTrampa();
             venus.digerirPresa();

             perro.hacerSonido();
             perro.traerObjeto("pelota");

             gato.ronronear();
             gato.hacerSonido();

             zorro.excavarMadriguera();
             zorro.hacerSonido();

             // Acciones generales del Santuario
             santuario.listarSeres();
             santuario.respirarTodos();
             santuario.alimentarTodos();
             santuario.reproducirTodos();
         }
     }
