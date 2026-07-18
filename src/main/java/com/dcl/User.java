package com.dcl;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class User implements InitializingBean, DisposableBean {
	
	public void CreationId() {
		System.out.println("User id created");
	}
	
	public void RunningId() {
		System.out.println("User id is working Properly");
	}
	
	public void AccontDeletation() {
		System.out.println("User account is deleted");
		
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("User account-ID is deleted successfully");
		
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("User id created successfully valid");
		
	}
	

}
