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

public class DisplayCompleteDetailsAllTut {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			// create tutorial dao instance
			TutorialDaoImpl dao = new TutorialDaoImpl();
			dao.getCompleteDetails().forEach(t -> {
				System.out.println("Tut dtls " + t);
				System.out.println("Author " + t.getAuthor());
				System.out.println("Topic " + t.getTopic());
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
