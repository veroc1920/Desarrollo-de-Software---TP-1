package logistica.modelo;

import logistica.enums.EstadoPaquete;

public class Paquete {
    // Atributos de la clase Paquete, son privados para que puedan accederse solo a través 
    // de los métodos de la clase y proteger los datos.
    private String id;
    private String destinatario;
    private String direccionEnvio;
    private double peso;
    private EstadoPaquete estado;

    // Constructor vacío
    public Paquete() {
        
    }

    //Constructor con parámetros
    public Paquete(String id, String destinatario, String direccionEnvio, double peso) {
        this.id = id;
        this.destinatario = destinatario;
        this.direccionEnvio = direccionEnvio;
        this.peso = peso;
        this.estado = EstadoPaquete.EN_PREPARACION;
    }

    //Getters, permite ver la info pero no cambiarla directamente
    //No hay setters porque no tiene sentido realizar cambios directos a los atributos, 
    // el estado se cambia a través de los métodos específicos.
    public String getId() {
        return id;
    }       
    public String getDestinatario() {
        return destinatario;
    }
    public String getDireccionEnvio() {
        return direccionEnvio;
    }
    public double getPeso() {
        return peso;
    }
    public EstadoPaquete getEstado() {
        return estado;
    }

    //Métodos que cambian el estado del paquete:
    public void recibir() {
        this.estado = EstadoPaquete.ENTREGADO;
    }
    public void prepararEnvio() {
        this.estado = EstadoPaquete.EN_PREPARACION;
    }
    public void distribuir() {
        this.estado = EstadoPaquete.EN_DISTRIBUCION;
    }
    public void devolver() {
        this.estado = EstadoPaquete.DEVUELTO;
    }
    @Override
    public String toString() {
        return "Paquete{" +
                "id='" + id + '\'' +
                ", destinatario='" + destinatario + '\'' +
                ", direccionEnvio='" + direccionEnvio + '\'' +
                ", peso=" + peso +
                ", estado=" + estado +
                '}';
    }
}
