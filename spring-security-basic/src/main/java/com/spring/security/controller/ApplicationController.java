package com.spring.security.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The Class ApplicationController.
 *
 * @author ChanakaKarunarathna
 */


@RestController
@RequestMapping("/auth")
public class ApplicationController {

	@RequestMapping("/getmsg")
	public String greeting() {
		return "This is Spring security !";
	}
}
