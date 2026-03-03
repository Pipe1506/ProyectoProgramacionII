package dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Compra {

    private int idCompra;
    private Usuario usuario;
    private Evento evento;
    private List<DetalleCompra> detalles = new ArrayList<>();
    private LocalDateTime fechaCompra = LocalDateTime.now();
    private LocalDateTime fechaLimitePago = fechaCompra.plusHours(24);
    private EstadoCompra estado = EstadoCompra.RESERVADO;
    private double valorTotal;
    private Pago pago;

    public void agregarDetalle(DetalleCompra detalle) {
        detalles.add(detalle);
        valorTotal += detalle.calcularSubtotal();
    }

    public boolean estaVencida() {
        return LocalDateTime.now().isAfter(fechaLimitePago);
    }
}
