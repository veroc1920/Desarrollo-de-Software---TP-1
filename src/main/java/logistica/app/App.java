package logistica.app;

import logistica.modelo.Envio;
import logistica.modelo.EnvioEstandar;
import logistica.modelo.EnvioExpress; 
import logistica.modelo.EnvioInternacional;
import logistica.modelo.Paquete;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Envio> envios = new ArrayList<>(); //Crea una lista para almacenar los envíos.

        Paquete p1 = new Paquete("P0001", "Juan Pérez", "Rivadavia 12, Villa Regina", 10);
        Paquete p2 = new Paquete("P0002", "Sara García", "Sarmiento 45, Bariloche", 20);
        Paquete p3 = new Paquete("P0003", "Carlos López", "Mitre 78, Cipolletti", 15);
        Paquete p4 = new Paquete("P0004", "Ana Martínez", "Brasil", 5);
       

        EnvioEstandar estandar = new EnvioEstandar("E0001");
        estandar.agregarPaquete(p1);
        estandar.agregarPaquete(p2);

        EnvioExpress express = new EnvioExpress("E0002");
        express.agregarPaquete(p3);

        EnvioInternacional internacional = new EnvioInternacional("E0003", "Brasil");
        internacional.agregarPaquete(p4);

        envios.add(estandar);
        envios.add(express);
        envios.add(internacional);

        System.out.println("Iniciando envíos...");
        for (Envio e: envios) {
            e.iniciarEnvio();
        }

        System.out.println("\n=== ESTADO DE PAQUETES ===");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        
        System.out.println("\nFinalizando envíos...");
        for (Envio e: envios) {
            e.finalizarEnvio();
        }

        System.out.println("\n=== Resumen de Jornada ===");
        for (Envio e: envios) {
            System.out.println(e);
        }
    }
}

