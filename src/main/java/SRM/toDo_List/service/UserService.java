package SRM.toDo_List.service;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SRM.toDo_List.model.UserModel;
import SRM.toDo_List.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repository;
	
	public int registerUser(UserModel model) throws SQLException{
		return repository.registerUser(model);
	}
	public UserModel loginuser(UserModel user) throws SQLException{
		return repository.loginUser(user);
	}
	

}
