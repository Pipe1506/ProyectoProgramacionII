package dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Evento {

    private int idEvento;
    private String nombre;
    private LocalDate fecha;
    private String hora;
    private String lugar;
    private String patrocinador;
    private double valorBase;
    private int totalBoletas;

    private List<Seccion> secciones = new ArrayList<>();

    public boolean esEventoVigente() {
        return fecha.isAfter(LocalDate.now());
    }
}
