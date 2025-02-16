package org.pankaj.repository;

import org.pankaj.model.AdminLogin;
import org.pankaj.model.CustomerLogin;

public interface UserRegisterRepository {
	public boolean registerUser(CustomerLogin login);
	public boolean registerUser(AdminLogin login);
}
