package com.ticketmaster.repository;

import com.ticketmaster.model.ConcertEvent;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConcertEventRepository extends JpaRepository<ConcertEvent, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM ConcertEvent c WHERE c.id = :id")
    Optional<ConcertEvent> findByIdWithPessimisticLock(@Param("id") Long id);
}