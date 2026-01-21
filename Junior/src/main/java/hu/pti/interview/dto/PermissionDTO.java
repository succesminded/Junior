package hu.pti.interview.dto;

public class PermissionDTO {

	private String code;
	private String name;

	public PermissionDTO() {
	}

	public PermissionDTO(Long id, String code, String name) {
		this.code = code;
		this.name = name;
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
}
