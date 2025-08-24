package com.YusufZiya.Handler;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiError<E> {
	
	private Integer status;
	
	
	private Exception<E>  exception;

}
