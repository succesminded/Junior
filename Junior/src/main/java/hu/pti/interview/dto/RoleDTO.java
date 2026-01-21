package hu.pti.interview.dto;

import java.util.Set;

public class RoleDTO {

	private String code;
	private String name;
	private Set<PermissionDTO> permissions;

	public RoleDTO() {
	}

	public RoleDTO(String code, String name, Set<PermissionDTO> permissions) {
		this.code = code;
		this.name = name;
		this.permissions = permissions;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public Set<PermissionDTO> getPermissions() {
		return permissions;
	}

	public void setPermissions(Set<PermissionDTO> permissions) {
		this.permissions = permissions;
	}
}
