package gestion;

import dto.*;

import java.util.ArrayList;
import java.util.List;

public class GestionCompras {

    private List<Compra> compras = new ArrayList<>();

    public Compra reservarBoletas(Usuario usuario, Evento evento, List<DetalleCompra> detalles) {

        int totalBoletas = detalles.stream()
                .mapToInt(DetalleCompra::getCantidadBoletas)
                .sum();

        if (totalBoletas > 10) {
            throw new IllegalArgumentException("Máximo 10 boletas por compra");
        }

        Compra compra = new Compra();
        compra.setIdCompra(compras.size() + 1);
        compra.setUsuario(usuario);
        compra.setEvento(evento);

        detalles.forEach(compra::agregarDetalle);

        compras.add(compra);

        return compra;
    }

    public List<Compra> listarComprasPorUsuario(String cedula) {
        return compras.stream()
                .filter(c -> c.getUsuario().getCedula().equals(cedula))
                .toList();
    }
}