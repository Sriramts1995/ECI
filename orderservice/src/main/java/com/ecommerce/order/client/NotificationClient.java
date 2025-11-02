package com.ecommerce.order.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.PostExchange;

import com.ecommerce.order.pojo.Notification;

/**Notification client service call
 * 
 *
 *
 */
public interface NotificationClient {

	@PostExchange("/api/v1/notification")
	ResponseEntity<?> sendNotification(@RequestBody Notification notificaiton); 
 

    
}
