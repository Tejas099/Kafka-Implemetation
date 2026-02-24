package com.tag.com_kafka_demo.model.requestmodel;

import lombok.Data;

@Data
public class OrdersRequestModel {
	
	private String msg;

    private String email;
	
    private String username;
	
	private String password;
	
	private String role;

}
