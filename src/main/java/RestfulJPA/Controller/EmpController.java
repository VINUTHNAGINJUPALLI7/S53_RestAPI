package RestfulJPA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import RestfulJPA.Model.Employee;
import RestfulJPA.Repository.EmpRepository;

@RestController
@RequestMapping("/emp")
public class EmpController {
@Autowired //Autowired is used to inject EmpRepository
EmpRepository empRepository;
@PostMapping("/save")
public ResponseEntity<String> addEmployee(@RequestBody Employee e) {
	Employee ob= empRepository.save(e); //saves object e in database
	return ResponseEntity.ok("Data saved successfully.");
}
}
