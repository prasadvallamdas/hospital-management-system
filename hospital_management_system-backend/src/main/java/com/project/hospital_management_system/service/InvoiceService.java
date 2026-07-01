package com.project.hospital_management_system.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.project.hospital_management_system.entity.Appointment;
import com.project.hospital_management_system.entity.Invoice;
import com.project.hospital_management_system.enums.AppointmentStatus;
import com.project.hospital_management_system.enums.InvoiceStatus;
import com.project.hospital_management_system.exception.AppointmentIdNotFound;
import com.project.hospital_management_system.repo.AppointmentRepo;
import com.project.hospital_management_system.repo.InvoiceRepo;
import com.project.hospital_management_system.util.ResponseStructure;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepo invoiceRepo;

    @Autowired
    private AppointmentRepo appointmentRepo;

    // GENERATE INVOICE
    @Transactional
    public ResponseEntity<ResponseStructure<Invoice>> generateInvoice(int appointmentId) {
        
        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new AppointmentIdNotFound());

        // Safety Check: Only bill for completed appointments
        if (appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new RuntimeException("Cannot generate invoice. Appointment is not marked as COMPLETED.");
        }

        Invoice invoice = new Invoice();
        invoice.setAppointment(appointment);
        invoice.setPatient(appointment.getPatient());
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setStatus(InvoiceStatus.PENDING);

        // Fetch Medicine Price directly from your Prescription entity
        double medPrice = 0.0;
        if (appointment.getPrescription() != null) {
            medPrice = appointment.getPrescription().getMedicinePrice();
        }
        invoice.setMedicinePrice(medPrice);

        // Calculate Totals (Assuming standard 500 Consultation Fee + 18% Tax)
        double consultationFee = invoice.getConsultationFee();
        double subTotal = consultationFee + medPrice;
        double calculatedTax = subTotal * 0.18; 
        
        invoice.setTax(calculatedTax);
        invoice.setTotalAmount(subTotal + calculatedTax);

        Invoice savedInvoice = invoiceRepo.save(invoice);

        return new ResponseEntity<>(
                new ResponseStructure<Invoice>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Invoice generated successfully")
                        .setData(savedInvoice),
                HttpStatus.CREATED);
    }

    // FETCHALL INVOICES BY PATIENT
    public ResponseEntity<ResponseStructure<List<Invoice>>> getInvoicesByPatient(int patientId) {
        List<Invoice> invoices = invoiceRepo.findByPatientPatientId(patientId);
        
        return new ResponseEntity<>(
                new ResponseStructure<List<Invoice>>()
                        .setStatusCode(HttpStatus.OK.value())
                        .setMessage("Invoices fetched successfully")
                        .setData(invoices),
                HttpStatus.OK);
    }

}