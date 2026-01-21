package hu.pti.interview.controller;

import java.util.Collection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import hu.pti.interview.dto.UserDTO;
import hu.pti.interview.service.UserService;

@RestController
public class UserController {

	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/read")
	public UserDTO readUser(
						) {
		
		UserDTO userDto = null;
		
		userDto = userService.readUser();
		                              
		return userDto;
	}
	
	@PostMapping("/create")
	public UserDTO createUser(
			@PathVariable String name,
			@PathVariable String email,
			@PathVariable Collection<String> roles
								) {
		
		UserDTO userDto = null;                            
		
		userDto = userService.createUser(name, email, roles);
		
		return userDto;
	}
	
	@PostMapping("/update")
	public UserDTO updateUser(
			@PathVariable String name,
			@PathVariable String email,
			@PathVariable Collection<String> roles) {
		
		UserDTO userDto = null;
		
		userDto = userService.updateUser(name, email, roles);
		                              
		return userDto;
	}
	
	@PostMapping("/delete")
	public void deleteUser(
			@PathVariable String name,
			@PathVariable String email) {
		
		userService.deleteUser(name, email);
	}
}
