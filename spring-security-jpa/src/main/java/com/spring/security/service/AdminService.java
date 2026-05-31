package com.spring.security.service;

import com.spring.security.model.User;

/**
 * The Interface AdminService.
 *
 * @author ChanakaKarunarathna
 */

public interface AdminService {

	void addUserByAdmin(User user) throws Exception;

}
