public interface PasarelaPago {

    void procesarPago(double monto);

    boolean validarConexion();
}
