package in.ky.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ky.main.entity.EmployeeEntity;
import in.ky.main.service.EmployeeService;

@RestController
public class EmpController {

	
	@Autowired
	private EmployeeService empService;
	
	
	@PostMapping("/public/addEmp")
	public EmployeeEntity addEmp(@RequestBody EmployeeEntity emp) {
		return empService.saveEmployee(emp);
		
	}
	@GetMapping("/user/id/{myId}")
	public EmployeeEntity getEmployee(@PathVariable long myId) {
		return empService.getEmployeebyId(myId);
	}
	
	@GetMapping("/admin/info")
	public List<EmployeeEntity> getAllEmployeeDetails(){
		return empService.getAllEmployees();
	}
}
