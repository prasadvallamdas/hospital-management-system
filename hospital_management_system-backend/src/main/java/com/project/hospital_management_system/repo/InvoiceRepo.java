package com.project.hospital_management_system.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.hospital_management_system.entity.Invoice;

public interface InvoiceRepo extends JpaRepository<Invoice, Integer> {
    
    // Custom query to fetch all invoices for a specific patient
    List<Invoice> findByPatientPatientId(int patientId);
    
}