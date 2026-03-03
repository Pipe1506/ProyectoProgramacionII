package dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DetalleCompra {

    private String zona;
    private int cantidadBoletas;
    private double valorUnitario;

    public double calcularSubtotal() {
        return cantidadBoletas * valorUnitario;
    }
}