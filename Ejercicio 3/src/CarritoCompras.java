public class CarritoCompras {

    private PasarelaPago pasarela;
    private double totalCompra;

    public CarritoCompras(PasarelaPago pasarela, double totalCompra) {
        this.pasarela = pasarela;
        this.totalCompra = totalCompra;
    }

    public void finalizarCompra() {
        System.out.println(" Total a cobrar: $" + totalCompra);
        pasarela.procesarPago(totalCompra);
    }
}
