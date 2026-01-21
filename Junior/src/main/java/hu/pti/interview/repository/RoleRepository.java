package hu.pti.interview.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import hu.pti.interview.model.Role;

@Repository
public interface RoleRepository extends CrudRepository<Role, Integer> {

	Optional<Role> findByCode(String code);

	void save(String roleCode);
}
