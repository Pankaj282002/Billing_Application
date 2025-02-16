package org.pankaj.repository;

import org.pankaj.model.AdminLogin;
import org.pankaj.model.CustomerLogin;
import java.util.*;
public class UserRegisterRepositoryImpl implements UserRegisterRepository{

	List regCustList = new Vector();
	@Override
	public boolean registerUser(CustomerLogin login) {
		boolean b = regCustList.add(login);
		return b;
	}

	@Override
	public boolean registerUser(AdminLogin login) {
		// TODO Auto-generated method stub
		return false;
	}

}
