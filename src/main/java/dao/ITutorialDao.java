package dao;

import java.util.List;

import pojos.Tutorial;

public interface ITutorialDao {
	String addNewTutorial(Tutorial tutorial, Long authorId,Long topicId);
	//get all tutorial details : only tut
	List<Tutorial> getAllTutorials();
	//get complete tutorial details : tut , topic , author
	List<Tutorial> getCompleteDetails();
	//Search tutorial by topic name
	List<Tutorial> findByTopicName(String topicName);
	
}
