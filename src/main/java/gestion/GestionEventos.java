package com.proyecto.gestion;

import dto.Evento;
import persistencia.EventoDAO;

import java.util.List;

public class GestionEventos {

    private final EventoDAO eventoDAO;

    public GestionEventos(EventoDAO eventoDAO) {
        this.eventoDAO = eventoDAO;
    }

    public void crearEvento(Evento evento) {
        eventoDAO.guardarEvento(evento);
    }

    public List<Evento> listarEventosDisponibles() {
        return eventoDAO.obtenerEventos()
                .stream()
                .filter(Evento::esEventoVigente)
                .toList();
    }
}