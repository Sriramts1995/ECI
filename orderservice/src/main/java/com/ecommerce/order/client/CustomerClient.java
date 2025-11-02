package com.ecommerce.order.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;

import com.ecommerce.order.pojo.Customer;

/**Customer client call micro service
 * 
 *
 *
 */
public interface CustomerClient {

	@GetExchange("/api/v1/customers/{customerId}")
	ResponseEntity<Customer> getCustomerById(@PathVariable Integer customerId);
}
