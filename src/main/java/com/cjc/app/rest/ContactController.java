package com.cjc.app.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Contact;
import com.cjc.app.service.ContactService;

@RestController
@RequestMapping(value = "/api/v1/")
public class ContactController {

	@Autowired
	private ContactService contactservice;
	
	//-----------------------------------------------------------------------------------
						//URL : POST:http://localhost:9090/api/v1/contacts
			//Here we register/create new contact in database
	//-----------------------------------------------------------------------------------
	@PostMapping(value = "/contacts")
	public ResponseEntity<Contact> addContact(@RequestBody Contact contact)
	{
		Contact savedContact = contactservice.addContact(contact);
		if(savedContact != null)
		{
			return new ResponseEntity<Contact>(savedContact, HttpStatus.CREATED);
		}
		return new ResponseEntity<Contact>(HttpStatus.NO_CONTENT);
	}
	
	//-----------------------------------------------------------------------------------
						//URL : GET:http://localhost:9090/api/v1/contacts/{}
					//Here we get one contact in database
	//-----------------------------------------------------------------------------------
	@GetMapping(value = "/contacts/{contactId}")
	public ResponseEntity<Contact> getContact(@PathVariable int contactId)
	{
		Contact contact = contactservice.getContact(contactId);
		if(contact != null)
		{
			return new ResponseEntity<Contact>(contact, HttpStatus.OK);
		}
		return new ResponseEntity<Contact>(HttpStatus.NO_CONTENT);
	}
	
	//-----------------------------------------------------------------------------------
						//URL : GET:http://localhost:9090/api/v1/contacts
							//Here we can get all contacts in database
	//-----------------------------------------------------------------------------------
	@GetMapping(value = "/contacts")
	public ResponseEntity<List<Contact>> getAllContact()
	{
		List<Contact> list = contactservice.getAllContact();
		if(!list.isEmpty())
		{
			return new ResponseEntity<List<Contact>>(list, HttpStatus.OK);
		}
		return new ResponseEntity<List<Contact>>(HttpStatus.NO_CONTENT);
	}
	
	//-----------------------------------------------------------------------------------
						//URL : PUT:http://localhost:9090/api/v1/contacts/{}
						//Here we can edit contact in database
	//-----------------------------------------------------------------------------------
	@PutMapping(value = "/contacts/{contactId}")
	public ResponseEntity<Contact> editContact(@PathVariable int contactId, @RequestBody Contact contact)
	{
		Contact editedContact = contactservice.editContact(contactId,contact);
		if(editedContact != null)
		{
			return new ResponseEntity<Contact>(editedContact, HttpStatus.OK);
		}
		return new ResponseEntity<Contact>(HttpStatus.NO_CONTENT);
	}
	
	//-----------------------------------------------------------------------------------
						//URL : DELETE:http://localhost:9090/api/v1/contacts/{}
					//Here we can delete contact in database
	//-----------------------------------------------------------------------------------
	@DeleteMapping(value = "/contacts/{contactId}")
	public ResponseEntity<String> deleteContact(@PathVariable int contactId)
	{
		String msg = contactservice.deleteContact(contactId);
		return ResponseEntity.ok(msg);
	}
}
