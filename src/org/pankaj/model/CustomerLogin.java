package org.pankaj.model;

public class CustomerLogin extends User {

	private String address;
	private final String role="customer";
	
	public CustomerLogin() {}
	public CustomerLogin(String name, String email, String contact, String username, String password, String address){
		super(name,email,contact,username,password); //pass to parent
		this.address = address;
	}
	
}
