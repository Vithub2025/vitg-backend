package com.vitg.serviceimpl;

import java.math.BigDecimal;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.vitg.dto.PaymentRequestDTO;
import com.vitg.dto.PaymentResponseDTO;
import com.vitg.entity.Payment;
import com.vitg.entity.Student;
import com.vitg.repository.PaymentRepository;
import com.vitg.repository.StudentRepository;
import com.vitg.service.PaymentService;


@Service
public class PaymentServiceImpl implements PaymentService{
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private PaymentRepository paymentRepository;
	
//  @Value("${razorpay.key}")
    private String key;

 //   @Value("${razorpay.secret}")
    private String secret;

	@Override
	public PaymentResponseDTO createOrder(PaymentRequestDTO requestDto) throws RazorpayException {
		  RazorpayClient razorpay = new RazorpayClient(key, secret);

		    BigDecimal gstAmount = requestDto.getAmount().multiply(BigDecimal.valueOf(0.18));
		    BigDecimal totalAmount = requestDto.getAmount().add(gstAmount);

		    JSONObject orderRequest = new JSONObject();
		    orderRequest.put("amount", totalAmount.multiply(BigDecimal.valueOf(100)).intValue()); // in paise
		    orderRequest.put("currency", requestDto.getCurrency());
		    orderRequest.put("receipt", UUID.randomUUID().toString());
		    orderRequest.put("payment_capture", 1);

		    Order order = razorpay.orders.create(orderRequest);

		    // Save Payment to DB
		    Student student = studentRepository.findById(requestDto.getStudentId())
		        .orElseThrow(() -> new RuntimeException("Student not found with ID: " + requestDto.getStudentId()));

		    Payment payment = Payment.builder()
		        .razorpayOrderId(order.get("id"))
		        .currency(requestDto.getCurrency())
		        .amount(requestDto.getAmount())
		        .gstAmount(gstAmount)
		        .totalAmount(totalAmount)
		        .status("CREATED")
		        .student(student)
		        .build();

		    paymentRepository.save(payment);

		    return PaymentResponseDTO.builder()
		        .razorpayOrderId(order.get("id"))
		        .currency(requestDto.getCurrency())
		        .amount(((Integer) order.get("amount"))) // in paise
		        .key(key)
		        .build();
	}

	@Override
	public String confirmPayment(String orderId, String paymentId, String signature) throws Exception {
		    String payload = orderId + "|" + paymentId;
		    String expectedSignature = hmacSHA256(payload, secret);
		    if (!expectedSignature.equals(signature)) {
		        return "Invalid signature";
		    }
            
		    // Update payment details

		    Payment payment = paymentRepository.findByRazorpayOrderId(orderId)
		            .orElseThrow(() -> new RuntimeException("Payment not found" + orderId));

		    payment.setRazorpayPaymentId(paymentId);
		    payment.setStatus("PAID");

		  //  paymentRepository.save(payment);

		    // 3. Also, update student's registration status if needed
		    Student student = payment.getStudent();
		    student.setRegistrationStatus(true);

		    // 4. Save updated payment and student
		    studentRepository.save(student); // Since cascade is enabled, saving student also saves payment

		    return "Payment verified and saved successfully";
	}
	   private String hmacSHA256(String data, String key) throws Exception {
	        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
	        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "HmacSHA256");
	        sha256_HMAC.init(secretKey);
	        byte[] hash = sha256_HMAC.doFinal(data.getBytes());
	        return Hex.encodeHexString(hash);
	    }

}
