package SRM.toDo_List.controller;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import SRM.toDo_List.model.UserModel;
import SRM.toDo_List.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	private UserService service;
	
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/about")
	public String about() {
		return "about";
	}
	
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	@PostMapping("/register1")
	public String registerUser(UserModel model) throws SQLException{
		int result=service.registerUser(model);
		if(result>0) {
			return "redirect:/login";
		}
		return "redirect:/register";	
	}
	@PostMapping("/login1")
	public String loginuser(UserModel user) throws SQLException{
		UserModel result=service.loginuser(user);
		if(result!=null) {
			return "redirect:/mainpage";
		}
		return "redirect:/login";
	}

}
