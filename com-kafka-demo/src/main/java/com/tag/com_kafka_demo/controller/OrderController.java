package com.tag.com_kafka_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tag.com_kafka_demo.model.requestmodel.OrdersRequestModel;
import com.tag.com_kafka_demo.service.OrderService;

@RestController
@RequestMapping("/kafka")
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	@PostMapping("/order")
	public ResponseEntity<?> placeOrder(@RequestBody OrdersRequestModel order) {
		
		return orderService.placeOrderPublisher(order);
	}

}
