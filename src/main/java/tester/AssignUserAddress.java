package tester;

import static utils.HibernateUtils.*;

import org.hibernate.SessionFactory;

import dao.AddressDaoImpl;
import dao.TopicDaoImpl;
import dao.UserDaoImpl;
import pojos.Address;
import pojos.Topic;
//import pojos.Role;
import pojos.User;

import java.time.LocalDate;
import java.util.*;

public class AssignUserAddress {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			//create topic dao instance
			AddressDaoImpl dao = new AddressDaoImpl();
			System.out.println("Enter user id - ");
			long userId = sc.nextLong();
			System.out.println("Enter adr dtl : adrLine1 , adrLine2 , city , state , coutry , zipCode - ");
			Address adr = new Address(sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.next());
			System.out.println(dao.assignUserAddress(userId, adr));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
