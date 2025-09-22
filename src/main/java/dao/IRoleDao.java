package dao;

import java.util.Set;

import pojos.Role;
import pojos.UserRole;

public interface IRoleDao {
	String addRole(Role role);
	//add a method to find role by its name(enum)
	Role FindByRoleName(UserRole roleName);
	//add a method to map role enums -> role entities
}
