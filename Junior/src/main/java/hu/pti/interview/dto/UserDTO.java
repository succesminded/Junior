package hu.pti.interview.dto;

import java.util.Set;

public class UserDTO {

	private String name;
	private String email;
	private Set<RoleDTO> roles;

	public UserDTO() {
	}

	public UserDTO(String name, String email, Set<RoleDTO> roles) {
		this.name = name;
		this.email = email;
		this.roles = roles;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Set<RoleDTO> getRoles() {
		return roles;
	}

	public void setRoles(Set<RoleDTO> roles) {
		this.roles = roles;
	}
}
