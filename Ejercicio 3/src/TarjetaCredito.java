public class TarjetaCredito implements PasarelaPago {

    private String numTarjeta;
    private String titular;
    private String cvv;

    public TarjetaCredito(String numTarjeta, String titular, String cvv) {
        this.numTarjeta = numTarjeta;
        this.titular = titular;
        this.cvv = cvv;
    }

    @Override
    public boolean validarConexion() {
        System.out.println("Conectando con el banco...");
        return numTarjeta.length() == 16 && cvv.length() == 3;
    }

    @Override
    public void procesarPago(double monto) {
        if (validarConexion()) {
            System.out.println("Tarjeta de Credito: debitando $" + monto + " a nombre de: " + titular + "...");
            System.out.println("Pago con Tarjeta Aprobado");
        }
    }
}
