package com.project.hospital_management_system.entity;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.hospital_management_system.enums.InvoiceStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Invoice extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int invoiceId;
    
    private double consultationFee = 500.0; 
    // Default fee, can be overridden by Doctor's specific fee
    
    private double medicinePrice = 0.0;
    private double tax = 0.0;
    private double totalAmount;
    private LocalDate invoiceDate;
    
    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

    // Links to the specific visit
    @OneToOne
    @JoinColumn(name = "appointment_id")
    @JsonIgnore
    private Appointment appointment;

    // Links to the Patient paying the bill
    @ManyToOne
    @JoinColumn(name = "patient_id")
    @JsonIgnore
    private Patient patient;

    // Getters and Setters
    public int getInvoiceId() { 
    		return invoiceId; 
    	}
    
    public void setInvoiceId(int invoiceId) { 
    		this.invoiceId = invoiceId; 
    	}
    
    public double getConsultationFee() { 
    		return consultationFee; 
    	}
    
    public void setConsultationFee(double consultationFee) { 
    		this.consultationFee = consultationFee; 
    	}
    
    public double getMedicinePrice() { 
    		return medicinePrice; 
    	}
    
    public void setMedicinePrice(double medicinePrice) { 
    		this.medicinePrice = medicinePrice; 
    	}
    
    public double getTax() { 
    		return tax; 
    	}
    
    public void setTax(double tax) { 
    		this.tax = tax; 
    	}
    
    public double getTotalAmount() { 
    		return totalAmount; 
    	}
    
    public void setTotalAmount(double totalAmount) { 
    		this.totalAmount = totalAmount; 
    	}
    
    public LocalDate getInvoiceDate() { 
    		return invoiceDate; 
    	}
    
    public void setInvoiceDate(LocalDate invoiceDate) { 
    		this.invoiceDate = invoiceDate; 
    	}
    
    public InvoiceStatus getStatus() { 
    		return status; 
    	}
    
    public void setStatus(InvoiceStatus status) { 
    		this.status = status; 
    	}
    
    public Appointment getAppointment() { 
    		return appointment; 
    	}
    
    public void setAppointment(Appointment appointment) { 
    		this.appointment = appointment; 
    	}
    
    public Patient getPatient() { 
    		return patient; 
    	}
    
    public void setPatient(Patient patient) { 
    		this.patient = patient; 
    	}
    
}