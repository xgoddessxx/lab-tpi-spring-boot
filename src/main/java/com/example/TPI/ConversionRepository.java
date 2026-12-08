package com.example.TPI;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversionRepository extends JpaRepository<ConversionRecord, Long> {
}
