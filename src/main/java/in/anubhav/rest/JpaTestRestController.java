package in.anubhav.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.anubhav.entity.Person;
import in.anubhav.jpa.IPersonRepo;

@RestController
public class JpaTestRestController {

	@Autowired
	private IPersonRepo personRepo;

	public JpaTestRestController(IPersonRepo personRepo) {
		super();
		this.personRepo = personRepo;
	}

	// ONE TO ONE PERSON-AADHAR REST API
	@PostMapping("/add-person")
	public Person addPerson(@RequestBody Person person) {
		return personRepo.save(person);

	}

}
