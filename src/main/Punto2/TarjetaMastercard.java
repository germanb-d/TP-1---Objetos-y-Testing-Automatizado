package Punto2;

public class TarjetaMastercard extends TarjetaCredito {

    @Override
    public double aplicarDescuento(Pedido pedido) {
        double totalPlatos = pedido.obtenerPreciosPlatos();
        double total = pedido.obtenerTotal();

        return total - (totalPlatos * 0.02);
    }
}