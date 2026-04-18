package com.colegio.notificacion.domain.ports;

import com.colegio.notificacion.domain.model.Notificacion;

import java.util.List;
import java.util.Optional;

public interface NotificacionRepositoryPort {

    Notificacion guardar(Notificacion notificacion);

    List<Notificacion> listarTodas();

    Optional<Notificacion> buscarPorId(Long id);

    void eliminar(Long id);
}