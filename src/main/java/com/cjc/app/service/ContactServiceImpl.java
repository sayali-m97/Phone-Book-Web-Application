package com.cjc.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Contact;
import com.cjc.app.repository.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService{

	@Autowired
	private ContactRepository contactrepository;
	
	@Override
	public Contact addContact(Contact contact) {
		return contactrepository.save(contact);
	}
	
	@Override
	public Contact getContact(int contactId) {
		 return contactrepository.findById(contactId).get();
	}
	
	@Override
	public List<Contact> getAllContact() {
		return contactrepository.findAll();
	}
	
	@Override
	public Contact editContact(int contactId, Contact contact) {
		if(contactrepository.existsById(contactId))
		{
			contact.setContactId(contactId);
			return contactrepository.save(contact);
		}
		return null;
	}
	
	@Override
	public String deleteContact(int contactId) {
		if(contactrepository.existsById(contactId))
		{
			contactrepository.deleteById(contactId);
			String msg = "Record deleted successfully for given id ......." + contactId;
			return msg;
		}
		return "Record is not available for given id........ " + contactId;
	}
}
