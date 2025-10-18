package com.anonim.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

import com.anonim.controller.IChatController;
import com.anonim.dto.DtoMessage;
import com.anonim.service.IChatService;

@Controller
public class ChatControllerImpl implements IChatController{

	@Autowired
	private IChatService chatService;

	
	@MessageMapping("/chat/sendMessage/{roomId}")
	@Override
	public void processChatMessaging(@DestinationVariable Integer roomId, @Payload DtoMessage dtoMessage) {
		
		chatService.saveAndBroadcastMessage(roomId, dtoMessage);
		
	}


	@MessageMapping("/chat/addUser/{roomId}")
	@Override
	public void addUserRoom(@DestinationVariable Integer roomId, @Payload DtoMessage dtoMessage) {

		chatService.addUserRoom(roomId, dtoMessage);
	}

	
	@MessageMapping("/chat/leaveUser/{roomId}")
	@Override
	public void leaveUserRoom(@DestinationVariable Integer roomId, @Payload DtoMessage dtoMessage) {
		
		chatService.leaveUserRoom(roomId, dtoMessage);
	}
		
}
