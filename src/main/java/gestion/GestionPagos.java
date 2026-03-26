package gestion;

import dto.*;

public class GestionPagos {

    public boolean registrarPago(Compra compra, Pago pago) {

        if (compra.estaVencida()) {
            compra.setEstado(EstadoCompra.CANCELADO);
            return false;
        }

        if (pago.getValorPagado() != compra.getValorTotal()) {
            return false;
        }

        compra.setPago(pago);
        compra.setEstado(EstadoCompra.PAGADO);

        return true;
    }
}