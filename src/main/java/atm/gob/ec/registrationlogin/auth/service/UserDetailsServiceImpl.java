package atm.gob.ec.registrationlogin.auth.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import atm.gob.ec.registrationlogin.auth.model.AM_USUARIOS_SISTEMA;
import atm.gob.ec.registrationlogin.auth.repository.UserRepository;
import atm.gob.ec.registrationlogin.auth.model.AM_USUARIO_ROLES;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{
    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) {
        AM_USUARIOS_SISTEMA user = userRepository.findByUsername(username);
        if (user == null) throw new UsernameNotFoundException(username);

        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();
        for (AM_USUARIO_ROLES role : user.getRoles()){
            grantedAuthorities.add(new SimpleGrantedAuthority(role.getID_ROL()));
        }

        return new org.springframework.security.core.userdetails.User(user.getID_USUARIO(), user.getCLAVE(), grantedAuthorities);
    }
}
