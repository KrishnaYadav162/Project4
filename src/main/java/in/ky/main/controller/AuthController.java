package in.ky.main.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ky.main.entity.EmployeeEntity;
import in.ky.main.security.JwtUtil;
import in.ky.main.service.CustomUserDetailsService;

@RestController
public class AuthController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private CustomUserDetailsService userDetailsService;
	
	
    @PostMapping("/public/login")
	public Map<String,String> loginPage(@RequestBody EmployeeEntity emp){
    	authenticationManager.authenticate(
    			new UsernamePasswordAuthenticationToken(emp.getUsername(),emp.getPassword()));
        UserDetails userDetails=userDetailsService.loadUserByUsername(emp.getUsername());
        
        String token=jwtUtil.generateToken(userDetails);
		return Map.of("token",token);
	}
	
}
