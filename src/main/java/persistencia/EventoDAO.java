package persistencia;


import dto.Evento;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {

    private final List<dto.Evento> eventos = new ArrayList<>();

    public void guardarEvento(dto.Evento evento) {
        eventos.add(evento);
    }

    public List<dto.Evento> obtenerEventos(){
        return eventos;
    }
}
