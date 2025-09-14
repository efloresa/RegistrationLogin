package atm.gob.ec.registrationlogin.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import atm.gob.ec.registrationlogin.auth.model.AM_USUARIO_ROLES;

public interface RoleRepository extends JpaRepository<AM_USUARIO_ROLES, Long>{
	
}
