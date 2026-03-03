package dto;

import dto.MetodoPago;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Pago {

    private String numeroComprobante;
    private MetodoPago metodoPago;
    private double valorPagado;
    private LocalDateTime fechaPago = LocalDateTime.now();
}