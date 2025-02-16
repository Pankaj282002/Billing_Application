package org.pankaj.model;

public class AdminLogin extends User {

	private final String role="admin";
	
	public AdminLogin() {}
	public AdminLogin(String name, String email, String contact, String username, String password){
		super(name,email,contact,username,password); //pass to parent
	}
}
