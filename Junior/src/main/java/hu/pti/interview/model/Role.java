package hu.pti.interview.model;

import java.util.List;

public class Role extends BaseEntity {

	private List<Permission> permissionList;

	public Role(List<Permission> permissionList) {
		super();
		this.permissionList = permissionList;
	}

	public List<Permission> getPermissionList() {
		return permissionList;
	}

	public void setPermissionList(List<Permission> permissionList) {
		this.permissionList = permissionList;
	}
	
	public void addToPermissionList(Permission permission) {
		this.permissionList.add(permission);
	}
	
	public void deleteFromPermissionList(Permission permission) {
		this.permissionList.remove(permission);
	}
	
}
