package com.tesla.parts_tracker.repository;

import com.tesla.parts_tracker.model.TeslaPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeslaPartRepository extends JpaRepository<TeslaPart, Long> {
}