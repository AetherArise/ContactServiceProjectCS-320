/*Author: Megan Wasner
 * 11/24/26
 * CS-320
 * JUnit testing for proper contact inputs
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {
	
	@Test
	
	//lining up all appropriate inputs
		
	void Validcontacttest() {
		Contact contact = new Contact("10101", "Megan","Wasner","7983246531", "369 Pear Pl");
		assertTrue(contact.getContactId().equals("10101"));
		assertTrue(contact.getFirstName().equals("Megan"));
		assertTrue(contact.getLastName().equals("Wasner"));
		assertTrue(contact.getPhone().equals("7983246531"));
		assertTrue(contact.getAddress().equals("369 Pear Pl"));
		
	}
	
	@Test
	//testing route if contact id is too long
	void testContactIdTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("789789789789","Megan","Wasner","7983246531","369 Pear Pl");
			
		});
	}
	
	@Test
	//testing route if first name > 10 characters
	void testFirstName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact ("10101","Hollandaise","Wasner","7983246531", "369 Pear Pl");
			
		});
	}
	
	@Test
	//testing route if last name > 10 characters
	void testLastName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("10101","Megan","MockingBird","7983246531","369 Pear Pl");
		});
	}
	
	@Test
	//testing right phone number length
	void testPhone() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("10101","Megan","Wasner","789789789789","369 Pear Pl");
			
		});
	}
	
	@Test
	//testing correct address length
	
	void testAddress() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("10101","Megan","Wasner","7983246531","789456 Super Duper Looper Long Street Name");
		});
	}
	
	@Test
	//Testing update fields. included all except contact ID since it is non-updatable
	
	void testContactUpdateFields() {
		Contact contact = new Contact("10101","Megan","Wasner","7893246531","369 Pear Pl");
		contact.setFirstName("Trinity");
		contact.setLastName("Angel");
		contact.setPhone("4562319854");
		contact.setAddress("4509 Orange Dr");
		
		assertEquals("Trinity", contact.getFirstName());
		assertEquals("Angel", contact.getLastName());
		assertEquals("4562319854", contact.getPhone());
		assertEquals("4509 Orange Dr", contact.getAddress());
	}
		
	
}
