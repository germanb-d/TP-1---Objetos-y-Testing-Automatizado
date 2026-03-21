package Punto2;

public class TarjetaComarcaPlus extends TarjetaCredito {

    @Override
    public double aplicarDescuento(Pedido pedido) {
        double total = pedido.obtenerTotal();
        return total - (total * 0.02);
    }
}