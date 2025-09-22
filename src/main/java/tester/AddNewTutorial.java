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

public class AddNewTutorial {

	public static void main(String[] args) {
		try (SessionFactory sf = getSf(); Scanner sc = new Scanner(System.in)) {
			//create tutorial dao instance
			TutorialDaoImpl dao = new TutorialDaoImpl();
			System.out.println("Enter tutorial details : tital - pub date(yr-mn-dd) ");
			String title = sc.next();
			LocalDate pubDate = LocalDate.parse(sc.next());
			sc.nextLine();
			System.out.println("Enter tuto contents");
			String contents = sc.nextLine();
			Tutorial newTut = new Tutorial(title, pubDate, contents);
			System.out.println("Enter author id and topic id");
			System.out.println(dao.addNewTutorial(newTut, sc.nextLong(), sc.nextLong()));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
