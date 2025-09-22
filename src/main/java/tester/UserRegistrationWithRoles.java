package tester;

import static utils.HibernateUtils.*;

import org.hibernate.SessionFactory;

import dao.RoleDaoImpl;
import dao.UserDaoImpl;
import pojos.Role;
//import pojos.Role;
import pojos.User;
import pojos.UserRole;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class UserRegistrationWithRoles {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			// create dao instance
			UserDaoImpl dao = new UserDaoImpl();
			RoleDaoImpl roleDao = new RoleDaoImpl();
			System.out.println("Enter user details fn - ls - email - password ");
			User user = new User(sc.next(), sc.next(), sc.next(), sc.next());
			sc.nextLine();
			// System.out.println(dao.registerUser());
			System.out.println("Enter Roles : admin,author,customer");
			// how to convert space seprated strings-->set
			Set<UserRole> set = Arrays.stream(sc.nextLine().split(" "))// String[]
					.map(s -> UserRole.valueOf(s.toUpperCase())) // Stream<Userrole : enum>
					.collect(Collectors.toSet());// Set<UserRole>
			//convert Set<UserRole>-->set<UserRole>
		   Set<Role> roles = set.stream()//stream <UserRole : enum>
			.map(r -> roleDao.FindByRoleName(r)) //Stream<Role entity>
			.collect(Collectors.toSet());
			System.out.println("Roles " + roles);
			System.out.println(dao.registerUserWithRoles(user, roles));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
