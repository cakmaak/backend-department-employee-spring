package com.YusufZiya.Handler;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Exception<E> {
	
	private String hostName;
	
	
	private String path;
	
	
	private Date createTime;
	
	
	private E message;

}
