package hu.pti.interview.service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hu.pti.interview.dto.RoleDTO;
import hu.pti.interview.dto.UserDTO;
import hu.pti.interview.model.Role;
import hu.pti.interview.repository.RoleRepository;
import hu.pti.interview.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;

	@Autowired
	public UserService(UserRepository userRepository, RoleRepository roleRepository) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
	}

	/**
	  * Új felhasználó létrehozása.
	 * Létrehoz egy új felhasználót a paraméterben megkapott adatok alapján.
	 * Amennyiben nem létező szerepkör érkezik paraméterben, abban az esetben
	 * IllegalArgumentException kivételt dob tartalmazva a nem létező szerepköröket
	 *
	 * @param name      felhasználó neve
	 * @param roleCodes felhasználóhoz hozzáadandó szerepkörök
	 * @return létrehozott felhasználó
	 */
	public UserDTO createUser(String name, String email, Collection<String> roleCodes) {
		
		UserDTO userDto = null;
		
		Set<RoleDTO> roleDtoSet = new HashSet<RoleDTO>();
		
		for(String role : roleCodes) {
			
			Optional<Role> checkRole = roleRepository.findByCode(role);
			
			if(checkRole == null) {
				throw new IllegalArgumentException();
			}
			else {
				RoleDTO roleDto = new RoleDTO(
												role,
												null,
												null
												);
				roleDtoSet.add(roleDto);
			}
				
			
			
		}
		
		userDto = new UserDTO(
								name,
								email,
								roleDtoSet);
		
		return userDto;
	}

	public UserDTO readUser() {
		// TODO Auto-generated method stub
		return null;
	}

	public UserDTO updateUser(String name, String email, Collection<String> roles) {
		// TODO Auto-generated method stub
		return null;
	}

	public void deleteUser(String name, String email) {
		// TODO Auto-generated method stub
		
	}

}
