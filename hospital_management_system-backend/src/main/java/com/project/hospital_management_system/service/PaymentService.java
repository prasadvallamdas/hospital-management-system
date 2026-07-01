//package com.project.hospital_management_system.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.project.hospital_management_system.dao.PaymentDao;
//import com.project.hospital_management_system.entity.Payment;
//import com.project.hospital_management_system.exception.PaymentIdNotFound;
//import com.project.hospital_management_system.util.ResponseStructure;
//
//@Service
//public class PaymentService {
//
//	@Autowired
//	PaymentDao paymentDao;
//	
//	public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment) {
//		if(payment !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Payment>()
//						.setStatusCode(HttpStatus.CREATED.value())
//						.setMessage("Successfully Payment created in DB")
//						.setData(paymentDao.savePayment(payment)), 
//					HttpStatus.CREATED);
//		} else {
//			throw new PaymentIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Payment>> fetchPaymentById(int paymentId) {
//		Payment payment = paymentDao.fetchPaymentById(paymentId);
//		if(payment !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Payment>()
//						.setStatusCode(HttpStatus.FOUND.value())
//						.setMessage("Successfully Payment fetched in DB")
//						.setData(payment), 
//					HttpStatus.FOUND);
//		} else {
//			throw new PaymentIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Payment>> deletePaymentById(int paymentId) {
//		Payment payment = paymentDao.fetchPaymentById(paymentId);
//		if(payment !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Payment>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Payment deleted in DB")
//						.setData(paymentDao.deletePaymentById(paymentId)), 
//					HttpStatus.OK);
//		} else {
//			throw new PaymentIdNotFound();
//		}
//	}
//	
//	public ResponseEntity<ResponseStructure<Payment>> updatePaymentById(int oldPaymentId,Payment newPayment) {
//		Payment payment = paymentDao.fetchPaymentById(oldPaymentId);
//		if(payment !=null) {
//			return new ResponseEntity<>(
//					new ResponseStructure<Payment>()
//						.setStatusCode(HttpStatus.OK.value())
//						.setMessage("Successfully Payment updated in DB")
//						.setData(paymentDao.updatePaymentById(oldPaymentId,newPayment)), 
//					HttpStatus.OK);
//		} else {
//			throw new PaymentIdNotFound();
//		}
//	}
//	
//	public List<Payment> fetchAllPayment(){
//		return paymentDao.fetchAllPayment(); 
//	}
//}


package com.project.hospital_management_system.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.hospital_management_system.repo.InvoiceRepo;
import com.project.hospital_management_system.repo.PaymentRepo;
import com.project.hospital_management_system.entity.Invoice;
import com.project.hospital_management_system.entity.Payment;
import com.project.hospital_management_system.enums.InvoiceStatus;
import com.project.hospital_management_system.enums.PaymentStatus;
import com.project.hospital_management_system.exception.PaymentIdNotFound;
import com.project.hospital_management_system.util.ResponseStructure;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;

import jakarta.transaction.Transactional;

@Service
public class PaymentService {

    @Autowired 
    private PaymentRepo paymentRepo;
    
    @Autowired
    private InvoiceRepo invoiceRepo;
    
    // SAVE PAYMENT
    public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment) {
        return new ResponseEntity<>(
                new ResponseStructure<Payment>()
                    .setStatusCode(HttpStatus.CREATED.value())
                    .setMessage("Successfully Payment created")
                    .setData(paymentRepo.save(payment)), 
                HttpStatus.CREATED);
    }
    
    // FETCH PAYMENT
    public ResponseEntity<ResponseStructure<Payment>> fetchPaymentById(int paymentId) {
        return new ResponseEntity<>(
                new ResponseStructure<Payment>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Payment fetched")
                    .setData(paymentRepo.findById(paymentId).orElseThrow(() -> new PaymentIdNotFound())), 
                HttpStatus.OK);
    }
    
    // DELETE PAYMENT
    public ResponseEntity<ResponseStructure<Payment>> deletePaymentById(int paymentId) {
        Payment payment = paymentRepo.findById(paymentId).orElseThrow(() -> new PaymentIdNotFound());
        paymentRepo.delete(payment);
        
        return new ResponseEntity<>(
                new ResponseStructure<Payment>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Payment deleted")
                    .setData(payment), 
                HttpStatus.OK);
    }
    
    // UPDATE PAYMENT
    public ResponseEntity<ResponseStructure<Payment>> updatePaymentById(int oldPaymentId, Payment newPayment) {
        Payment existingPayment = paymentRepo.findById(oldPaymentId).orElseThrow(() -> new PaymentIdNotFound());
        
        existingPayment.setPaymentName(newPayment.getPaymentName());
        existingPayment.setPaymentType(newPayment.getPaymentType());
        existingPayment.setPaymentAmount(newPayment.getPaymentAmount());
        existingPayment.setPaymentTransactionId(newPayment.getPaymentTransactionId());
        
        if(newPayment.getPaymentStatus() != null) {
            existingPayment.setPaymentStatus(newPayment.getPaymentStatus());
        }
        
        return new ResponseEntity<>(
                new ResponseStructure<Payment>()
                    .setStatusCode(HttpStatus.OK.value())
                    .setMessage("Successfully Payment updated")
                    .setData(paymentRepo.save(existingPayment)), 
                HttpStatus.OK);
    }
    
    // PROCESS PAYMENT
    @Transactional
    public ResponseEntity<ResponseStructure<Payment>> processPayment(int invoiceId, Payment payment) {
        
        // 1. Fetch the Invoice
        Invoice invoice = invoiceRepo.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice ID not found."));

        // 2. Safety Check: Prevent double payments
        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new RuntimeException("This invoice has already been paid.");
        }

        // 3. Process the Payment details
        payment.setInvoice(invoice);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setPaymentAmount(invoice.getTotalAmount()); // Automatically pull the exact amount owed
        
        // Simulate a banking Transaction ID (e.g., TXN-A1B2C3D4)
        payment.setPaymentTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        
        // Set your enum status (Adjust "SUCCESS" to whatever you named it in your PaymentStatus enum)
        payment.setPaymentStatus(PaymentStatus.SUCCESS); 

        // 4. Update the Invoice Status
        invoice.setStatus(InvoiceStatus.PAID);

        // 5. Save everything to the database
        Payment savedPayment = paymentRepo.save(payment);
        invoiceRepo.save(invoice); // Save the updated PAID status

        return new ResponseEntity<>(
                new ResponseStructure<Payment>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Payment successful. Invoice marked as PAID.")
                        .setData(savedPayment),
                HttpStatus.CREATED);
    }
    
    // CREATE RAZORPAY ORDER
    @Transactional
    public ResponseEntity<ResponseStructure<Payment>> createRazorpayOrder(int invoiceId) throws Exception {
        
        Invoice invoice = invoiceRepo.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found."));

        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new RuntimeException("This invoice has already been paid.");
        }

        // 1. Initialize Razorpay Client (Get these keys from your Razorpay Dashboard)
        RazorpayClient razorpay = new RazorpayClient("YOUR_KEY_ID", "YOUR_KEY_SECRET");

        // 2. Create the Order Request
        JSONObject orderRequest = new JSONObject();
        // Razorpay expects the amount in the smallest currency unit (paise for INR). So ₹500 becomes 50000.
        orderRequest.put("amount", invoice.getTotalAmount() * 100); 
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "inv_" + invoiceId);

        // 3. Create the order on Razorpay's servers
        Order razorpayOrder = razorpay.orders.create(orderRequest);

        // 4. Save the pending payment attempt in your database
        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setPaymentAmount(invoice.getTotalAmount());
        // Save the Razorpay Order ID so we can verify it later
        payment.setPaymentTransactionId(razorpayOrder.get("id")); 
        payment.setPaymentStatus(PaymentStatus.PENDING); 

        Payment savedPayment = paymentRepo.save(payment);

        return new ResponseEntity<>(
                new ResponseStructure<Payment>()
                        .setStatusCode(HttpStatus.CREATED.value())
                        .setMessage("Razorpay Order Created")
                        .setData(savedPayment),
                HttpStatus.CREATED);
    }
    
    // VERIFY PAYMENT
    @Transactional
    public ResponseEntity<ResponseStructure<Payment>> verifyPaymentSignature(Map<String, String> responsePayload) {
        
        // These three values will be sent by your React frontend after the user pays
        String razorpayOrderId = responsePayload.get("razorpay_order_id");
        String razorpayPaymentId = responsePayload.get("razorpay_payment_id");
        String razorpaySignature = responsePayload.get("razorpay_signature");
        
        String secret = "YOUR_KEY_SECRET"; // Must match the secret from your Razorpay Dashboard

        try {
            // Create the JSON object expected by Razorpay's verification utility
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", razorpayOrderId);
            options.put("razorpay_payment_id", razorpayPaymentId);
            options.put("razorpay_signature", razorpaySignature);

            // Razorpay runs a complex HMAC SHA256 cryptographic check here
            boolean isSignatureValid = Utils.verifyPaymentSignature(options, secret);

            if (isSignatureValid) {
                // 1. Find the pending payment we saved earlier
                Payment payment = paymentRepo.findByPaymentTransactionId(razorpayOrderId)
                        .orElseThrow(() -> new RuntimeException("Payment record not found for this Order ID"));

                // 2. Update Payment Status
                payment.setPaymentStatus(PaymentStatus.SUCCESS);
                
                // 3. Swap the temporary Order ID for the permanent Payment ID for future audits/refunds
                payment.setPaymentTransactionId(razorpayPaymentId); 

                // 4. Update the Invoice Status
                Invoice invoice = payment.getInvoice();
                invoice.setStatus(InvoiceStatus.PAID);

                // 5. Save the updates
                paymentRepo.save(payment);
                invoiceRepo.save(invoice);

                return new ResponseEntity<>(
                        new ResponseStructure<Payment>()
                                .setStatusCode(HttpStatus.OK.value())
                                .setMessage("Payment verified and successfully captured.")
                                .setData(payment),
                        HttpStatus.OK);
            } else {
                throw new RuntimeException("Payment signature verification failed. Potential fraud attempt.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error verifying payment: " + e.getMessage());
        }
    }
    
    //FETCHALL PAYMENT
    public List<Payment> fetchAllPayment() {
        return paymentRepo.findAll(); 
    }
}