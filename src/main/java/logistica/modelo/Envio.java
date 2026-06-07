package logistica.modelo;

import java.util.ArrayList;
import java.util.List;



//Creamos una clase abstracta que será padre de los diferentes envíos, usamos protected
// para que solo pueda ser accedida por las clases hijas.
public abstract class Envio {
    private String id;
    private List<Paquete> paquetes;
  
       
    //Constructor con parámetros, permite crear un envío con toda la información necesaria desde el inicio.
    public Envio(String id) {
        this.id = id;
        this.paquetes = new ArrayList<>();
        
    }

    public String getId() {
        return id;
    }

    public List<Paquete> getPaquetes() {
        return paquetes;
    }

    

    public void agregarPaquete(Paquete paquete) {
        if (paquetes.size() < 3) {
            paquetes.add(paquete);
        } else {
            System.out.println("No se pueden agregar más paquetes a este envío.");
        }
    }
    public abstract double calcularCostoEnvio();

    public void iniciarEnvio() {
        System.out.println("Envío iniciado con ID: " + id);
        for (Paquete p : paquetes) {
            p.prepararEnvio();
            p.distribuir();
        }
    }

    public void finalizarEnvio() {
        System.out.println("Envío finalizado con ID: " + id);
        for (Paquete p : paquetes) {
            p.recibir();
        }
    }

    @Override
    public String toString() {
        return "Envio{" +
                "id='" + id + '\'' +
                ", Costo=" + calcularCostoEnvio() +
                ", paquetes=" + paquetes.size() +
                '}';
    }
}
