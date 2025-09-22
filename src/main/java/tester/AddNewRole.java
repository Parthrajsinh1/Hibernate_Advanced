package tester;

import static utils.HibernateUtils.*;

import org.hibernate.SessionFactory;

import dao.RoleDaoImpl;
import dao.TopicDaoImpl;
import dao.UserDaoImpl;
import pojos.Role;
import pojos.Topic;
//import pojos.Role;
import pojos.User;
import pojos.UserRole;

import java.time.LocalDate;
import java.util.*;

public class AddNewRole {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			//create topic dao instance
			RoleDaoImpl roleDao = new RoleDaoImpl();
			System.out.println("Enter role name : ");
			System.out.println(roleDao.addRole(new Role(UserRole.valueOf(sc.next().toUpperCase()))));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
