package com.anonim.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;

import com.anonim.controller.IChatController;
import com.anonim.dto.DtoMessage;
import com.anonim.service.IChatService;

public class ChatControllerImpl implements IChatController{

	@Autowired
	private IChatService chatService;

	
	@MessageMapping("/chat/room/{roomId}")
	@Override
	public void processChatMessaging(@DestinationVariable Integer roomId, @Payload DtoMessage dtoMessage) {
		
		chatService.saveAndBroadcastMessage(roomId, dtoMessage);
		
	}
}
