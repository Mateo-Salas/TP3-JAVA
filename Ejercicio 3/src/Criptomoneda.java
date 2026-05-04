public class Criptomoneda implements PasarelaPago {

    private String direccionWallet;
    private String redBlockchain;

    public Criptomoneda(String direccionWallet, String redBlockchain) {
        this.direccionWallet = direccionWallet;
        this.redBlockchain = redBlockchain;
    }

    @Override
    public boolean validarConexion() {
        System.out.println("Conectando a la red " + redBlockchain + "...");
        return direccionWallet.length() == 42;
    }

    @Override
    public void procesarPago(double monto) {
        if (validarConexion()) {
            System.out.println("Criptomoneda: enviando " + monto + " a wallet " + direccionWallet + " en red " + redBlockchain + "...");
            System.out.println("Transaccion en blockchain confirmada");
        }
    }
}
