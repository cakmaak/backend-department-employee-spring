package com.YusufZiya.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorMessage {
	
	private MessageType messageType;
	
	private String ofStatitic;
	
	public String prepareErrorMessage() {
		
		StringBuilder builder =new StringBuilder();
		builder.append(messageType.getMessage());
		if (ofStatitic != null) {
			builder.append(" : " + ofStatitic);
			
		}
		return builder.toString();
		
	}
	
	

}
