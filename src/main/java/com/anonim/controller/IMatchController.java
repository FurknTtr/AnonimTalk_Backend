package com.anonim.controller;

import com.anonim.dto.DtoUser;
import com.anonim.dto.DtoUserUI;


public interface IMatchController {
	
	public DtoUserUI matchUsers(DtoUser user);
	
	
	public void leaveQueue(Integer id);
	
}
