package com.spring.security.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The Class NonSecurityController.
 *
 * @author ChanakaKarunarathna
 */

@RestController
@RequestMapping("/nonauth")
public class NonSecurityController {
	
	@RequestMapping("/getmsg")
	public String greeting() {
		return "Hello Spring!";
	}

}
