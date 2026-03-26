package persistencia;

import dto.Compra;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    private final List<Compra> compras = new ArrayList<>();

    public void guardarCompra(Compra compra) {
        compras.add(compra);
    }

    public List<Compra> obtenerComprasPorUsuario(String cedula) {
        return compras.stream()
                .filter(c -> c.getUsuario().getCedula().equals(cedula))
                .toList();
    }

    public List<Compra> obtenerTodas() {
        return compras;
    }
}
