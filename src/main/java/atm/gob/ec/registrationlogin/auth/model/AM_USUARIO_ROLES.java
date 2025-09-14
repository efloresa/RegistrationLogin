package atm.gob.ec.registrationlogin.auth.model;

import java.util.Date;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "am_usuario_roles")
public class AM_USUARIO_ROLES {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private String ID_EMPRESA;
    private String ID_USUARIO;
    private String ID_ROL;
    private String AUDIT_USUARIO_INGRESO;
    private String AUDIT_USUARIO_MODIFICACION;
    private String AUDIT_TERMINAL_INGRESO;
    private String AUDIT_TERMINAL_MODIFICACION;
    private Date AUDIT_FECHA_INGRESO;
    private Date AUDIT_FECHA_MODIFICACION;
    private String AUDIT_SERVIDOR_INGRESO;
    private String AUDIT_SERVIDOR_MODIFICACION;    

    public String getID_EMPRESA() {
		return ID_EMPRESA;
	}

	public void setID_EMPRESA(String iD_EMPRESA) {
		ID_EMPRESA = iD_EMPRESA;
	}

	public String getID_USUARIO() {
		return ID_USUARIO;
	}

	public void setID_USUARIO(String iD_USUARIO) {
		ID_USUARIO = iD_USUARIO;
	}

	public String getID_ROL() {
		return ID_ROL;
	}

	public void setID_ROL(String iD_ROL) {
		ID_ROL = iD_ROL;
	}

	public String getAUDIT_USUARIO_INGRESO() {
		return AUDIT_USUARIO_INGRESO;
	}

	public void setAUDIT_USUARIO_INGRESO(String aUDIT_USUARIO_INGRESO) {
		AUDIT_USUARIO_INGRESO = aUDIT_USUARIO_INGRESO;
	}

	public String getAUDIT_USUARIO_MODIFICACION() {
		return AUDIT_USUARIO_MODIFICACION;
	}

	public void setAUDIT_USUARIO_MODIFICACION(String aUDIT_USUARIO_MODIFICACION) {
		AUDIT_USUARIO_MODIFICACION = aUDIT_USUARIO_MODIFICACION;
	}

	public String getAUDIT_TERMINAL_INGRESO() {
		return AUDIT_TERMINAL_INGRESO;
	}

	public void setAUDIT_TERMINAL_INGRESO(String aUDIT_TERMINAL_INGRESO) {
		AUDIT_TERMINAL_INGRESO = aUDIT_TERMINAL_INGRESO;
	}

	public String getAUDIT_TERMINAL_MODIFICACION() {
		return AUDIT_TERMINAL_MODIFICACION;
	}

	public void setAUDIT_TERMINAL_MODIFICACION(String aUDIT_TERMINAL_MODIFICACION) {
		AUDIT_TERMINAL_MODIFICACION = aUDIT_TERMINAL_MODIFICACION;
	}

	public Date getAUDIT_FECHA_INGRESO() {
		return AUDIT_FECHA_INGRESO;
	}

	public void setAUDIT_FECHA_INGRESO(Date aUDIT_FECHA_INGRESO) {
		AUDIT_FECHA_INGRESO = aUDIT_FECHA_INGRESO;
	}

	public Date getAUDIT_FECHA_MODIFICACION() {
		return AUDIT_FECHA_MODIFICACION;
	}

	public void setAUDIT_FECHA_MODIFICACION(Date aUDIT_FECHA_MODIFICACION) {
		AUDIT_FECHA_MODIFICACION = aUDIT_FECHA_MODIFICACION;
	}

	public String getAUDIT_SERVIDOR_INGRESO() {
		return AUDIT_SERVIDOR_INGRESO;
	}

	public void setAUDIT_SERVIDOR_INGRESO(String aUDIT_SERVIDOR_INGRESO) {
		AUDIT_SERVIDOR_INGRESO = aUDIT_SERVIDOR_INGRESO;
	}

	public String getAUDIT_SERVIDOR_MODIFICACION() {
		return AUDIT_SERVIDOR_MODIFICACION;
	}

	public void setAUDIT_SERVIDOR_MODIFICACION(String aUDIT_SERVIDOR_MODIFICACION) {
		AUDIT_SERVIDOR_MODIFICACION = aUDIT_SERVIDOR_MODIFICACION;
	}

    private Set<AM_USUARIOS_SISTEMA> users;

    public Set<AM_USUARIOS_SISTEMA> getUsers() {
        return users;
    }

    public void setUsers(Set<AM_USUARIOS_SISTEMA> users) {
        this.users = users;
    }
}
