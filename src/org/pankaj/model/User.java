package org.pankaj.model;

public class User {

	// declare constrans 
	private String name;
	private String email;
	private String contact;
	private String username;
	private String password;
	
	// constructors
	public User() {}
	public User(String name, String email, String contact, String username, String password) {
		this.name = name;
		this.contact = contact;
		this.username = username;
		this .password = password;
	}
	
	// geter and seter method of constrans
	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name = name;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email){
		this.email = email;
	}
	
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	
	public String getUsername(){
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
