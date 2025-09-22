package dao;

import static utils.HibernateUtils.getSf;

import java.util.Set;
import pojos.*;
import org.hibernate.*;
import dao.*;
import pojos.User;
import pojos.UserRole;

public class UserDaoImpl implements IUserDao {

	@Override
	public String registerUser(User user) {
		// get session from SF
		Session session = getSf().getCurrentSession();
		// begin tx
		Transaction tx = session.beginTransaction();
		try {
			session.persist(user);
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
				throw e;
			}
		}
		return "New User registered with ID " + user.getId();
	}

	@Override
	public String registerUserWithRoles(User user, Set<Role> roles) {
		RoleDaoImpl roleDao = new RoleDaoImpl();
		// get session from SF
		Session session = getSf().getCurrentSession();
		// begin tx
		Transaction tx = session.beginTransaction();
		try {
			//establish uni dir link from user--->Role
			//call user.addrole(role)-- for Each roles
			//user.addRole(role) : role---new Role(..) OR findByRole name from the role dao layer ?
			roles.forEach(r->user.addRole(r));
			System.out.println(user.getRoles());
			session.persist(user);
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
				throw e;
			}
		}
		return "New User registered with ID " + user.getId();
	
	}

}
