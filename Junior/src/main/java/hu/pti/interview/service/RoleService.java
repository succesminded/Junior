package hu.pti.interview.service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hu.pti.interview.dto.PermissionDTO;
import hu.pti.interview.dto.RoleDTO;
import hu.pti.interview.model.Permission;
import hu.pti.interview.model.Role;
import hu.pti.interview.repository.PermissionRepository;
import hu.pti.interview.repository.RoleRepository;

@Service
public class RoleService {

	private final RoleRepository roleRepository;
	private final PermissionRepository permissionRepository;

	@Autowired
	public RoleService(RoleRepository roleRepository, PermissionRepository permissionRepository) {
		this.roleRepository = roleRepository;
		this.permissionRepository = permissionRepository;
	}

	/**
	/**
	 * Szerepkörök és elemi jogok létrehozása, összekapcsolása, módosítása
	 *
	 * Megvizsgálja, hogy létezik-e már az adott szerepkör/elemi jog adatbázisban a
	 * {@link RoleDTO#code} illetve {@link PermissionDTO#code} mezőjük alapján.
	 * Amennyiben nem létezik, akkor létrehozza őket. A paraméterben érkező
	 * struktúrának megfelelően alakítja ki adatbázisban is a szerepkörök és az
	 * elemi jogok közötti kapcsolatot. Azaz, amennyiben szükséges, létrehozza a
	 * szerepköröket/elemi jogokat adatbázisban, illetve módosítja a szerepkörök és
	 * elemi jogok összerendelését úgy, hogy azonos legyen a paraméterben érkező
	 * struktúrával
	 *
	 * @param roles szerepkörök és a hozzájuk tartozó elemi jogok
	 * @return a parméterben érkező szerepkörök frissített adatai
	 */
	public Collection<RoleDTO> createUpdateRolesAndPermissions(Collection<RoleDTO> roles) {
		
		for(RoleDTO role : roles) {
			
			String roleCode = role.getCode();
			
			Optional<Role> checkRole = roleRepository.findByCode(roleCode);
			
			if(checkRole == null) {
				roleRepository.save(roleCode);
			}
			
			Set<PermissionDTO> permList = role.getPermissions(); 
			
			for (PermissionDTO perm : permList) {
				
				String permCode = perm.getCode();
				
				Optional<Permission> checkPerm = permissionRepository.findByCode(permCode);
				
				if(checkPerm == null) {
					permissionRepository.save(permCode);
				}
				
			}
			
			
		}
		
		
		
		
		
		
		
		
		return null;
	}

}
