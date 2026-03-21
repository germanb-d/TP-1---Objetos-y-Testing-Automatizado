package Punto2;

public class TarjetaViedma extends TarjetaCredito {
    @Override
    public double aplicarDescuento(Pedido pedido) {
        return pedido.obtenerTotal(); // sin descuento
    }
}