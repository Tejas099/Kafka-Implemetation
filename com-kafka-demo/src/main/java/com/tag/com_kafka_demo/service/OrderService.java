package com.tag.com_kafka_demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.tag.com_kafka_demo.model.requestmodel.KafkaMsgUserEntity;
import com.tag.com_kafka_demo.model.requestmodel.OrdersRequestModel;

@EnableKafka
@Service
public class OrderService {
	
	@Autowired
	private KafkaTemplate<String, KafkaMsgUserEntity> kafkaTemplate;
	
	public ResponseEntity<?> placeOrderPublisher(OrdersRequestModel order) {
		
		KafkaMsgUserEntity users = new KafkaMsgUserEntity();
		
		users.setEmail(order.getEmail());
		users.setPassword(order.getPassword());
		users.setUsername(order.getUsername());
		users.setRole(order.getRole());
		users.setMsg(order.getMsg());
		
		//publishing a msg
		System.out.println("Msg Published of Topic tag to Kafka");
		
		sendMessage(users);
		
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}


	public void sendMessage(KafkaMsgUserEntity users) {
	    kafkaTemplate.send("tag", users);
	}
	
//	@KafkaListener(topics = "tag", containerFactory = "UserkafkaMsgkafkaListenerContainerFactory")
//	public void listenGroupFoo(KafkaMsgUserEntity users) {
//		System.out.println("Whole object passed: " + users.toString());
//		System.out.println("Received Message in group foo: " + users.getMsg());
//	}
}
