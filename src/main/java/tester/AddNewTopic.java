package tester;

import static utils.HibernateUtils.*;

import org.hibernate.SessionFactory;

import dao.TopicDaoImpl;
import dao.UserDaoImpl;
import pojos.Topic;
//import pojos.Role;
import pojos.User;

import java.time.LocalDate;
import java.util.*;

public class AddNewTopic {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			//create topic dao instance
			TopicDaoImpl dao = new TopicDaoImpl();
			System.out.println("Enter topic name");
			System.out.println(dao.addNewTopic(new Topic(sc.nextLine())));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
