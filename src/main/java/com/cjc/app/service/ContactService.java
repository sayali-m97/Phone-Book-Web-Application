package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Contact;

public interface ContactService {

	Contact addContact(Contact contact);

	Contact getContact(int contactId);

	List<Contact> getAllContact();

	Contact editContact(int contactId, Contact contact);

	String deleteContact(int contactId);

	

}
