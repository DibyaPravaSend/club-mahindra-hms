package com.paymentservice.client;

import org.apache.el.stream.Optional;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name="BOOKINGSERVICE")
public interface BookingClient {
	
	@PutMapping("/api/v1/booking/update-payment-status")
	public boolean updateBooking(@RequestParam long id) ;
		
}
