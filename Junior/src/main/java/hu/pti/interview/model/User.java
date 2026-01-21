package hu.pti.interview.model;

import java.util.List;

public class User extends BaseEntity {

	private List<Role> roleList;

	public User(List<Role> roleList) {
		super();
		this.roleList = roleList;
	}

	public List<Role> getRoleList() {
		return roleList;
	}

	public void setRoleList(List<Role> roleList) {
		this.roleList = roleList;
	}
	
	
	public void addToRoleList(Role role) {
		this.roleList.add(role);
	}
	
	public void deleteFromRoleList(Role role) {
		this.roleList.remove(role);
	}
	
	
	
}
