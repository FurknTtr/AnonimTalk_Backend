package com.anonim.controller;

import com.anonim.dto.DtoMessage;

public interface IChatController {
	public void processChatMessaging(Integer roomId, DtoMessage dtoMessage);
	
	public void addUserRoom(Integer roomId, DtoMessage dtoMessage);
	
	public void leaveUserRoom(Integer roomId, DtoMessage dtoMessage);
}
