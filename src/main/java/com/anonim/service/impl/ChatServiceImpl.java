package com.anonim.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.anonim.dto.DtoMessage;
import com.anonim.dto.DtoMessageUI;
import com.anonim.entity.MessageEntity;
import com.anonim.entity.RoomEntity;
import com.anonim.entity.UserEntity;
import com.anonim.repository.MessageRepository;
import com.anonim.repository.RoomRepository;
import com.anonim.repository.UserRepository;
import com.anonim.service.IChatService;

import jakarta.transaction.Transactional;


@Service
public class ChatServiceImpl implements IChatService{

	
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RoomRepository roomRepository;
	
	@Autowired
	private MessageRepository messageRepository;
	
	@Autowired
    private final SimpMessagingTemplate messagingTemplate;

    public ChatServiceImpl(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Sizin istediğiniz notifyMatchFound metodu
    public void notifyMatchFound(Integer userId1, Integer userId2, Integer roomId) {
        messagingTemplate.convertAndSendToUser(
            userId1.toString(),
            "/queue/match-notifications",
            roomId // Sadece roomId'yi gönderiyoruz
        );

        
        
        messagingTemplate.convertAndSendToUser(
            userId2.toString(),
            "/queue/match-notifications",
            roomId // Sadece roomId'yi gönderiyoruz
        );
    }

    
    @Transactional
	@Override
	public void saveAndBroadcastMessage(Integer roomId, DtoMessage dtoMessage) {
		
		RoomEntity room = roomRepository.getReferenceById(dtoMessage.getRoomId());
		
		UserEntity sender = userRepository.getReferenceById(dtoMessage.getSenderId());
		
		MessageEntity messageInfo = new MessageEntity();
		
		messageInfo.setRoom(room);
		messageInfo.setSender(sender);
		messageInfo.setTime(dtoMessage.getTime());
		messageInfo.setContent(dtoMessage.getContent());
		
		MessageEntity savedMessage = messageRepository.save(messageInfo);
		
		//geriye verecegim mesajı ayarladım
		DtoMessageUI dtoMessageUI = new DtoMessageUI();
		
		dtoMessageUI.setMessageId(savedMessage.getMessageId());
		
		dtoMessageUI.setRoomId(savedMessage.getRoom().getRoomId());
		
		dtoMessageUI.setSenderId(savedMessage.getSender().getUserId());
		
		dtoMessageUI.setSenderNickName(savedMessage.getSender().getUserName());
		
		dtoMessageUI.setTimestamp(savedMessage.getTime());
		
		dtoMessageUI.setContent(savedMessage.getContent());
		
		messagingTemplate.convertAndSend("/topic/chat/room/" + dtoMessageUI.getRoomId(), dtoMessageUI);

	    System.out.println("Mesaj kaydedildi ve broadcast edildi: Oda " + dtoMessageUI.getRoomId() + " - " + dtoMessageUI.getSenderNickName() + ": " + dtoMessageUI.getContent());
	    
	}
    
    

}
