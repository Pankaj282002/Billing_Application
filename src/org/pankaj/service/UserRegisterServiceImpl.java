package org.pankaj.service;

import org.pankaj.model.AdminLogin;
import org.pankaj.model.CustomerLogin;
import org.pankaj.repository.UserRegisterRepository;
import org.pankaj.repository.UserRegisterRepositoryImpl;

public class UserRegisterServiceImpl implements UserRegisterService {

	UserRegisterRepository regRepo = new UserRegisterRepositoryImpl();
	@Override
	public boolean registerUser(CustomerLogin login) {
		// TODO Auto-generated method stub
		return regRepo.registerUser(login);
	}

	@Override
	public boolean registerUser(AdminLogin login) {
		// TODO Auto-generated method stub
		return false;
	}

}
