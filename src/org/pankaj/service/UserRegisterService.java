package org.pankaj.service;

import org.pankaj.model.AdminLogin;
import org.pankaj.model.CustomerLogin;

public interface UserRegisterService {
	public boolean registerUser(CustomerLogin login);
	public boolean registerUser(AdminLogin login);
}
