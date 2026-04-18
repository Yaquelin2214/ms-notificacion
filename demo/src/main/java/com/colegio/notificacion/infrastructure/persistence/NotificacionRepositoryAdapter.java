package com.colegio.notificacion.infrastructure.persistence;

import com.colegio.notificacion.domain.model.Notificacion;
import com.colegio.notificacion.domain.ports.NotificacionRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class NotificacionRepositoryAdapter
        implements NotificacionRepositoryPort {

    private final JpaNotificacionRepository repository;

    public NotificacionRepositoryAdapter(
            JpaNotificacionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Notificacion guardar(Notificacion n) {

        NotificacionEntity entity = new NotificacionEntity();

        entity.setRemitente(n.getRemitente());
        entity.setDestinatario(n.getDestinatario());
        entity.setTelefono(n.getTelefono());
        entity.setAsunto(n.getAsunto());
        entity.setMensaje(n.getMensaje());
        entity.setTipoEnvio(n.getTipoEnvio());
        entity.setEstado(n.getEstado());
        entity.setFecha(n.getFecha());

        repository.save(entity);

        return n;
    }

    @Override
    public List<Notificacion> listarTodas() {

        return repository.findAll()
                .stream()
                .map(this::convertir)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Notificacion> buscarPorId(Long id) {

        return repository.findById(id)
                .map(this::convertir);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    private Notificacion convertir(NotificacionEntity e) {

        Notificacion n = new Notificacion();

        n.setId(e.getId());
        n.setRemitente(e.getRemitente());
        n.setDestinatario(e.getDestinatario());
        n.setTelefono(e.getTelefono());
        n.setAsunto(e.getAsunto());
        n.setMensaje(e.getMensaje());
        n.setTipoEnvio(e.getTipoEnvio());
        n.setEstado(e.getEstado());
        n.setFecha(e.getFecha());

        return n;
    }
}