package com.spring.security.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 @author ChanakaKarunarathna
*/

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Role {
	
	@Id
	@GeneratedValue
	private int roleId;
	private String role;

}
