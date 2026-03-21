package Punto2;

public class TarjetaVisa extends TarjetaCredito {

    @Override
    public double aplicarDescuento(Pedido pedido) {
        double totalBebidas = pedido.obtenerPreciosBebidas();
        double total = pedido.obtenerTotal();

        return total - (totalBebidas * 0.03);
    }
}