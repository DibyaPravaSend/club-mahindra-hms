package com.paymentservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.paymentservice.client.BookingClient;
import com.paymentservice.dto.ProductRequest;
import com.paymentservice.dto.StripeResponse;
import com.paymentservice.service.StripeService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;

@RestController
@RequestMapping("/product/v1")
public class ProductCheckoutController {


    private StripeService stripeService;
    
    @Autowired
    private BookingClient bookingclient;

    public ProductCheckoutController(StripeService stripeService) {
        this.stripeService = stripeService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> checkoutProducts(@RequestBody ProductRequest productRequest) {
        StripeResponse stripeResponse = stripeService.checkoutProducts(productRequest);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(stripeResponse);
    }
    
    @GetMapping("/success")
    public ResponseEntity<String> getSuccess(@RequestParam("session_id") String sessionId, @RequestParam("booking_id")long id) {
    	Stripe.apiKey = "sk_test_51TRwaiCjI4vMNaZIxoA8zlnsnVhgmxdPnqtMdTk5dL0UGS6wvqkgXALRBnwfN7kHcbzlsxyExIJZ7WhjOZvCfx5x00aSjAtA9M"; 
    	 try {
             Session session = Session.retrieve(sessionId);
             String paymentStatus = session.getPaymentStatus();
             System.out.println(paymentStatus);
             System.out.println(session);

             if ("paid".equalsIgnoreCase(paymentStatus)) { // 
                 System.out.println("✅ Payment successful: true");
                 
               boolean result  = bookingclient.updateBooking(id);
               if(result) {
            	   //send email
               }
                 
                 return ResponseEntity.ok("Payment successful");
             } else {
                 System.out.println("❌ Payment not completed: false");
                 return ResponseEntity.status(400).body("Payment not completed");
             }

         } catch (StripeException e) {
             e.printStackTrace();
             return ResponseEntity.status(500).body("Stripe error occurred");
         }

    	
    	
    }
    
    @GetMapping("/cancel")
    public String getCancel() {
    	return "Cancelled";
    }
}

