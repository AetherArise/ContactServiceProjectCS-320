/*Author: Megan Wasner
 * CS-320
 * 11/24/26
 * outlining proper contactservice functions
 */

import java.util.ArrayList;
public class ContactService {

		private ArrayList<Contact> contactList = new ArrayList<Contact>();
		
		//add function
		
		public void addContact(Contact contact) {
			if (contact == null) {
				throw new IllegalArgumentException("Contact cannot be null!");
			}
			for (Contact c : contactList) {
				if(c.getContactId().equals(contact.getContactId())) {
					throw new IllegalArgumentException("Contact ID already exists");
				}
			}
			contactList.add(contact);
		}
		
		//delete function
		
		public void deleteContact(String contactId) {
			Contact contactToRemove = null;
			for (Contact c : contactList) {
				if(c.getContactId().equals(contactId)) {
					contactToRemove = c;
				}
			}
			if (contactToRemove == null) {
		        throw new IllegalArgumentException("Contact ID does not exist");
		    }
			
			contactList.remove(contactToRemove);
		}
		
		//update function
		
		//first name
		
		public void updateFirstName(String contactId, String updatedFirstName) {
		    Contact contactToUpdate = null;
		    
		    for (Contact c : contactList) {
		    	if (c.getContactId().equals(contactId)) {
		    		contactToUpdate = c;
		    		break;
		    	}
		    }
		    if (contactToUpdate == null) {
		    	throw new IllegalArgumentException("ID does not exist.");
		    }
		    contactToUpdate.setFirstName(updatedFirstName);
		}
		
		//last name 
		public void updateLastName(String contactId, String updatedLastName) {
		    Contact contactToUpdate = null;
		    
		    for (Contact c : contactList) {
		    	if (c.getContactId().equals(contactId)) {
		    		contactToUpdate = c;
		    		break;
		    	}
		    }
		    if (contactToUpdate == null) {
		    	throw new IllegalArgumentException("ID does not exist.");
		    }
		    contactToUpdate.setLastName(updatedLastName);
		}
		
		//phone
		
		public void updatePhone(String contactId, String updatedPhone) {
		    Contact contactToUpdate = null;
		    
		    for (Contact c : contactList) {
		    	if (c.getContactId().equals(contactId)) {
		    		contactToUpdate = c;
		    		break;
		    	}
		    }
		    if (contactToUpdate == null) {
		    	throw new IllegalArgumentException("ID does not exist.");
		    }
		    contactToUpdate.setPhone(updatedPhone);
		}
		
		//address
		
		public void updateAddress(String contactId, String updatedAddress) {
		    Contact contactToUpdate = null;
		    
		    for (Contact c : contactList) {
		    	if (c.getContactId().equals(contactId)) {
		    		contactToUpdate = c;
		    		break;
		    	}
		    }
		    if (contactToUpdate == null) {
		    	throw new IllegalArgumentException("ID does not exist.");
		    }
		    contactToUpdate.setAddress(updatedAddress);
		}

}
