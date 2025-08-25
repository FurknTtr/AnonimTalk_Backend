package com.anonim.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anonim.controller.IMatchController;
import com.anonim.dto.DtoUser;
import com.anonim.dto.DtoUserUI;
import com.anonim.service.IMatchService;


@RestController
@RequestMapping("/mainPage")
public class MatchControllerImpl implements IMatchController{

	@Autowired
	private IMatchService matchService;
	
	
	@PutMapping("/matchPage")
	@Override
	public DtoUserUI matchUsers(@RequestBody DtoUser user) {
		return matchService.UserRegisterAndAddQueue(user);
	}

	
	@DeleteMapping("/matchPage/{id}")
	@Override
	public void leaveQueue(@PathVariable Integer id) {
		matchService.leaveQueue(id);
	}

}
