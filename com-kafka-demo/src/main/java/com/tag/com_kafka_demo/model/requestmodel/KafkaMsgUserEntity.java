package com.tag.com_kafka_demo.model.requestmodel;

import lombok.Data;

@Data
public class KafkaMsgUserEntity {
	
	private String email;
	
    private String username;
	
	private String password;
	
	private String role;
	
	private String msg;

}
