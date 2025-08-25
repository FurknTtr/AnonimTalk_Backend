package com.anonim.service;

import com.anonim.dto.DtoMessage;

public interface IChatService {
	
	public void notifyMatchFound(Integer userId1, Integer userId2, Integer roomId);
	
		public void saveAndBroadcastMessage(Integer roomId, DtoMessage dtoMessage);
	
}
