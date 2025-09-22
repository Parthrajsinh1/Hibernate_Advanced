package dao;
import static utils.HibernateUtils.getSf;

import java.util.List;

import org.hibernate.*;

import pojos.Topic;
import pojos.Tutorial;
import pojos.User;
public class TutorialDaoImpl implements ITutorialDao{

	@Override
	public String addNewTutorial(Tutorial tutorial, Long authorId,Long topicId) {
		String mesg = "Adding new tut failed : invalid author or topic id !!!";
		//get session from SF
		Session session = getSf().getCurrentSession();
		//begin tx
		Transaction tx = session.beginTransaction();
		try {
			//1.get author(user) from it's id
			User author = session.get(User.class, authorId);
			//2.get topic details from it's id
			Topic topic = session.get(Topic.class, topicId);
			if(author!=null && topic != null) {
				//=> author and topic ids valid BUT the link is not yet established 1
				System.out.println(tutorial.getAuthor()+" "+tutorial.getTopic());// null null
				//establish uni dir link from tut --> topic
				tutorial.setTopic(topic);
				//establish uni dir link from tut --> topic
				tutorial.setAuthor(author);
				//tutorial : TRANSIENT
				session.persist(tutorial);	
				mesg="Added nw tutorial with id "+tutorial.getId() + " authored by " + author.getLastName()+" Under a topic "+topic.getTopicName();
			}
			tx.commit();
		}catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			throw e;
			}
		}
		return mesg;
	}

	@Override
	public List<Tutorial> getAllTutorials() {
		String jpql ="select t from Tutorial t";
		List<Tutorial> tuts = null;
		//get session from SF
		Session session = getSf().getCurrentSession();
		//begin tx
		Transaction tx = session.beginTransaction();
		try {
			tuts = session.createQuery(jpql, Tutorial.class).getResultList();
			tx.commit();
		}catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			throw e;
			}
		}
		return tuts;
	}

	@Override
	public List<Tutorial> getCompleteDetails() {
		String jpql = "select t from Tutorial t join fetch t.author join fetch t.topic";
		List<Tutorial> tuts = null;
		//get session from SF
		Session session = getSf().getCurrentSession();
		//begin tx
		Transaction tx = session.beginTransaction();
		try {
			tuts = session.createQuery(jpql, Tutorial.class).getResultList();
			tx.commit();
		}catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			throw e;
			}
		}
		return tuts;
	}

	@Override
	public List<Tutorial> findByTopicName(String topicName) {
		List<Tutorial> tuts = null;
		//String jpql ="select t from Tutorial t where t.topic.topicName=:nm"; -> cross join.
		//String jpql ="select t from Tutorial t join t.topic tp where t.topic.topicName=:nm"; //-> inner join -> only tutorial detail
		String jpql ="select t from Tutorial t join fetch t.topic tp where t.topic.topicName=:nm"; //-> inner join but fetch both detail topic and tutorials

		//get session from SF
		Session session = getSf().getCurrentSession();
		//begin tx
		Transaction tx = session.beginTransaction();
		try {
		    tuts = session.createQuery(jpql, Tutorial.class).setParameter("nm", topicName).getResultList();
			tx.commit();
		}catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			throw e;
			}
		}
		return tuts;
	}
	
}
