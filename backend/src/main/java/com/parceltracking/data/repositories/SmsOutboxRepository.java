package com.parceltracking.data.repositories;

import com.parceltracking.data.models.SmsOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmsOutboxRepository extends JpaRepository<SmsOutbox, Long> {
}