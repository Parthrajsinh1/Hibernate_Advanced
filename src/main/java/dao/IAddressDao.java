package dao;

import pojos.Address;
import pojos.Topic;

public interface IAddressDao {
	
	String assignUserAddress(long userId,Address adr);
}
