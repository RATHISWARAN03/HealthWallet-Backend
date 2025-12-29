package com.HealthWallet.Dao;

import com.HealthWallet.model.Users;

public interface UserDao {
	public Users getUser(String email);
	public boolean setUser(Users user);
}
