package com.colegio.notificacion.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNotificacionRepository
        extends JpaRepository<NotificacionEntity, Long> {
}