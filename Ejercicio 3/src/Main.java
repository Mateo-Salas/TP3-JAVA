import java.util.List;
import java.util.ArrayList;

void main() {

    TarjetaCredito tarjeta = new TarjetaCredito("1234567891234567", "Mateo Salas", "123");
    PayPal paypal = new PayPal("mateo@gmail.com", "Barcelona123");
    Criptomoneda cripto = new Criptomoneda("0x71C7656EC7ab88b098defB751B7401B5f6d8976F", "ETH");

    List<CarritoCompras> carritos = new ArrayList<>();
    carritos.add(new CarritoCompras(tarjeta, 7500.0));
    carritos.add(new CarritoCompras(paypal, 499.99));
    carritos.add(new CarritoCompras(cripto, 0.05));

    System.out.println("PROCESANDO PAGOS");

    int numero = 1;
    for (CarritoCompras carrito : carritos) {
        System.out.println(" Compra # " + numero);
        carrito.finalizarCompra();
        numero++;
    }
}




