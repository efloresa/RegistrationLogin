package atm.gob.ec.registrationlogin.auth.service;

import atm.gob.ec.registrationlogin.auth.model.AM_USUARIOS_SISTEMA;

public interface UserService {
    void save(AM_USUARIOS_SISTEMA user);

    AM_USUARIOS_SISTEMA findByUsername(String username);
}
