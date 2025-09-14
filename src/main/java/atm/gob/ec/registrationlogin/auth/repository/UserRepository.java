package atm.gob.ec.registrationlogin.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import atm.gob.ec.registrationlogin.auth.model.AM_USUARIOS_SISTEMA;

public interface UserRepository extends JpaRepository<AM_USUARIOS_SISTEMA, Long> {
    AM_USUARIOS_SISTEMA findByUsername(String username);
}
