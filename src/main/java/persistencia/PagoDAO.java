package persistencia;

import dto.Pago;
import java.util.ArrayList;
import java.util.List;

public class PagoDAO {

    private final List<Pago> pagos = new ArrayList<>();

    public void guardarPago(Pago pago) {
        pagos.add(pago);
    }
}
