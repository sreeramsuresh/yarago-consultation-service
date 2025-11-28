package com.yarago.consultation.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Service for generating unique numbers for examinations, consultations, and prescriptions
 */
@Service
public class NumberGeneratorService {

    private final AtomicInteger examinationCounter = new AtomicInteger(0);
    private final AtomicInteger consultationCounter = new AtomicInteger(0);
    private final AtomicInteger prescriptionCounter = new AtomicInteger(0);

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * Generate examination number: OPT-YYYYMMDD-XXXX
     */
    public String generateExaminationNumber() {
        String dateStr = LocalDate.now().format(DATE_FORMATTER);
        int sequence = examinationCounter.incrementAndGet();
        return String.format("OPT-%s-%04d", dateStr, sequence);
    }

    /**
     * Generate consultation number: CON-YYYYMMDD-XXXX
     */
    public String generateConsultationNumber() {
        String dateStr = LocalDate.now().format(DATE_FORMATTER);
        int sequence = consultationCounter.incrementAndGet();
        return String.format("CON-%s-%04d", dateStr, sequence);
    }

    /**
     * Generate prescription number: PRE-YYYYMMDD-XXXX
     */
    public String generatePrescriptionNumber() {
        String dateStr = LocalDate.now().format(DATE_FORMATTER);
        int sequence = prescriptionCounter.incrementAndGet();
        return String.format("PRE-%s-%04d", dateStr, sequence);
    }
}
