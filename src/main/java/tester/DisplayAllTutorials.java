package tester;

import static utils.HibernateUtils.*;

import org.hibernate.SessionFactory;

import dao.TopicDaoImpl;
import dao.TutorialDaoImpl;
import dao.UserDaoImpl;
import pojos.Topic;
import pojos.Tutorial;
//import pojos.Role;
import pojos.User;

import java.time.LocalDate;
import java.util.*;

public class DisplayAllTutorials {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			//create tutorial dao instance
			TutorialDaoImpl dao = new TutorialDaoImpl();
			dao.getAllTutorials().forEach(System.out::println);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
