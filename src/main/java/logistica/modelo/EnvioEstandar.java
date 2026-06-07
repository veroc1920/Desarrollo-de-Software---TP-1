package logistica.modelo;

public class EnvioEstandar extends Envio {
    
    public EnvioEstandar(String id) {
        super(id);
    }

    @Override
    public double calcularCostoEnvio() {
        return 1000; // Costo fijo para envíos estándar
    }
    
}
