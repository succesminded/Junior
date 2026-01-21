package hu.pti.interview.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import hu.pti.interview.model.Permission;

@Repository
public interface PermissionRepository extends CrudRepository<Permission, Integer> {

	Optional<Permission> findByCode(String code);

	void save(String permCode);
}
