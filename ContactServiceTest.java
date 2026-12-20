/* Author: Megan Wasner
 * CS-320
 * 11/24/26
 * JUnit Contact Service Tests for adding deleting and updating contacts.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {
	
	@Test
	//testing for valid contacts, null contacts, or any repeats
	void testContacts() {
		ContactService service = new ContactService();
		Contact tester = new Contact("009988","Mustard","Chicken","7894561230","1800 Coke Ct");
	
		service.addContact(tester);
	
		//this runs the duplicate test
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(tester);
		});
	
		//this runs the null test
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(null);
		
		});
	}
	
	@Test
	//testing for deleting contacts and non existing contacts
	
	void testDeleteContact() {
		ContactService service = new ContactService();
		Contact tester = new Contact("009988","Mustard","Chicken","7894561230","1800 Coke Ct");
		
		//adds contact and deletes it
		service.addContact(tester);
		service.deleteContact("009988");
		
		//this runs contact deletion again making sure non existant contacts dont produce errors
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("009988");
		});
		
	}
	
	@Test
	//tests all four updatable fields IF a contact ID exists
	
	void testUpdateContact() {
		ContactService service = new ContactService();
		Contact tester = new Contact("009988","Mustard","Chicken","7894561230","1800 Coke Ct");
		
		service.addContact(tester);
		
		service.updateFirstName("009988","Ketchup");
		service.updateLastName("009988","Beef");
		service.updatePhone("009988","0321654987");
		service.updateAddress("009988", "685 Tree Dr");
		
		
		
		assertEquals("009988", tester.getContactId());
		assertEquals("Ketchup", tester.getFirstName());
		assertEquals("Beef", tester.getLastName());
		assertEquals("0321654987", tester.getPhone());
		assertEquals("685 Tree Dr", tester.getAddress());
			
	}
	
}
