package atm.gob.ec.registrationlogin.auth.service;

import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import atm.gob.ec.registrationlogin.auth.model.AM_USUARIOS_SISTEMA;
import atm.gob.ec.registrationlogin.auth.repository.RoleRepository;
import atm.gob.ec.registrationlogin.auth.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public void save(AM_USUARIOS_SISTEMA user) {
        user.setCLAVE(bCryptPasswordEncoder.encode(user.getCLAVE()));
        user.setRoles(new HashSet<>(roleRepository.findAll()));
        userRepository.save(user);
    }

    @Override
    public AM_USUARIOS_SISTEMA findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
