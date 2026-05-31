package com.spring.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.security.model.User;
import com.spring.security.service.AdminService;

import lombok.extern.slf4j.Slf4j;

/**
 * The Class AdminController.
 *
 * @author ChanakaKarunarathna
 */

@RestController
@RequestMapping("/secure/rest/admin")
@Slf4j
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/add")
	public String addUserByAdmin(@RequestBody User user) {
		
		try {
			
			adminService.addUserByAdmin(user);
			
		} catch (Exception e) {
			log.error(e.getMessage());
			
			return "Error occured while adding user";
		}
		
		return "User added successfully";
	}

}
