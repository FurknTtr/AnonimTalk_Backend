package com.anonim.service;

import com.anonim.dto.DtoUser;
import com.anonim.dto.DtoUserUI;

public interface IMatchService {
	
	public DtoUserUI UserRegisterAndAddQueue(DtoUser user);
	
	public void leaveQueue(Integer id);
	
	
}
