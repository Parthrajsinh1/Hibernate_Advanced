package tester;
import static utils.HibernateUtils.getSf;
import org.hibernate.*;
import dao.*;
import pojos.Topic;
import pojos.User;
public class TopicDaoImpl implements ITopicDao{

	@Override
	public String addNewTopic(Topic topic) {
		//get session from SF
		Session session = getSf().getCurrentSession();
		//begin tx
		Transaction tx = session.beginTransaction();
		try {
			session.persist(topic);
			tx.commit();
		}catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			throw e;
			}
		}
		return "New Topic Added with ID "+topic.getId();
	}
	
}
