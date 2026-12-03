package SRM.toDo_List.service;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SRM.toDo_List.model.TaskModel;
import SRM.toDo_List.repository.toDo_List_Repository;

@Service
public class toDo_List_Service {
	
	@Autowired
	private toDo_List_Repository repository;
	
	public int addtask(TaskModel model) throws SQLException{
		return repository.addTask(model);
	}
	
	public int updatetask(TaskModel model) throws SQLException{
		return repository.updateTask(model);
	}
	public int deletetask(int id,int userid) throws SQLException{
		return repository.deleteTask(id, userid);
	}

}
