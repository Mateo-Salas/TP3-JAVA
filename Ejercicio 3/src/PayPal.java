public class PayPal implements PasarelaPago {

    private String email;
    private String contraseña;

    public PayPal(String email, String contraseña) {
        this.email = email;
        this.contraseña = contraseña;
    }

    @Override
    public boolean validarConexion() {
        System.out.println("Iniciando sesión en PayPal con " + email);
        return email.contains("@") && !contraseña.isEmpty();
    }

    @Override
    public void procesarPago(double monto) {
        if (validarConexion()) {
            System.out.println("PayPal: Transfiriendo $" + monto + " desde la cuenta " + email + "...");
            System.out.println("Transferencia  Completada");
        }
    }
}
