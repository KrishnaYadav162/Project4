package in.ky.main.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.ky.main.entity.EmployeeEntity;
import in.ky.main.repository.EmployeeRepository;


@Service
public class EmployeeService {
		
		@Autowired
		private  EmployeeRepository employeeRepository;
		
		@Autowired
		private PasswordEncoder passwordEncoder;
		
		
		
		public EmployeeEntity saveEmployee(EmployeeEntity emp) {
			
			emp.setPassword(passwordEncoder.encode(emp.getPassword()));
			return employeeRepository.save(emp);
		}
		
		public List<EmployeeEntity> getAllEmployees(){
			return employeeRepository.findAll();
		}
		public EmployeeEntity updateEmployee(long id, EmployeeEntity updateEmployee) {

		    EmployeeEntity emp = employeeRepository.findById(id).orElseThrow();

		    emp.setUsername(updateEmployee.getUsername());
		    emp.setEmail(updateEmployee.getEmail());

		    return employeeRepository.save(emp);
		}
		
		
		public void deleteEmployee(long id) {
			
			employeeRepository.deleteById(id);
			
		}
		
		public EmployeeEntity getEmployeebyId(long id) {
			return employeeRepository.findById(id).orElse(null);
		}
	}
