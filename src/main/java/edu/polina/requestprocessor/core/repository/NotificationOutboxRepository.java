package edu.polina.requestprocessor.core.repository;

import edu.polina.requestprocessor.core.model.entity.NotificationOutbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationOutboxRepository extends JpaRepository<NotificationOutbox, UUID> {

    @Query (value = """
            SELECT * FROM notification_outbox n
            WHERE n.sent = false
            ORDER BY n.created_at ASC
            LIMIT :batchSize
            """, nativeQuery = true)
    List<NotificationOutbox> findNotificationOutbox(@Param("batchSize") int batchSize);

    @Transactional
    @Modifying
    @Query("""
           UPDATE NotificationOutbox n
           SET n.sent = true
           WHERE n.id = :id
           """)
    void updateFieldSent(@Param("id") UUID id);

    @Transactional
    @Modifying
    @Query("""
           UPDATE NotificationOutbox n
           SET n.attempt = (n.attempt + 1)
           WHERE n.id = :id
           """)
    void incrementFieldAttempt(@Param("id") UUID id);
}