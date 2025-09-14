package atm.gob.ec.registrationlogin.auth.validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import atm.gob.ec.registrationlogin.auth.model.AM_USUARIOS_SISTEMA;
import atm.gob.ec.registrationlogin.auth.service.UserService;

@Component
public class UserValidator implements Validator {
    @Autowired
    private UserService userService;

    @Override
    public boolean supports(Class<?> aClass) {
        return AM_USUARIOS_SISTEMA.class.equals(aClass);
    }

    @Override
    public void validate(Object o, Errors errors) {
        AM_USUARIOS_SISTEMA user = (AM_USUARIOS_SISTEMA) o;

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "NotEmpty");
        if (user.getID_USUARIO().length() < 6 || user.getID_USUARIO().length() > 32) {
            errors.rejectValue("username", "Size.userForm.username");
        }
        
        if (userService.findByUsername(user.getID_USUARIO()) != null) {
            errors.rejectValue("username", "Duplicate.userForm.username");
        }

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password", "NotEmpty");
        if (user.getCLAVE().length() < 8 || user.getCLAVE().length() > 32) {
            errors.rejectValue("password", "Size.userForm.password");
        }

        if (!user.getPasswordConfirm().equals(user.getCLAVE())) {
            errors.rejectValue("passwordConfirm", "Diff.userForm.passwordConfirm");
        }
    }
}
