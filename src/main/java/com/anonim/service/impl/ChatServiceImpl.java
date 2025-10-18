package com.anonim.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.anonim.dto.DtoMessage;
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
        
    	messagingTemplate.convertAndSend(
    	        "/topic/match-notify/" + userId1,
    	        roomId
    	);
        
        
        messagingTemplate.convertAndSend(
                "/topic/match-notify/" + userId2,
                roomId
        );
    }

    
    @Transactional
	@Override
	public void saveAndBroadcastMessage(Integer roomId, DtoMessage dtoMessage) {
		
		RoomEntity room = roomRepository.getReferenceById(roomId);
		
		UserEntity sender = userRepository.getReferenceById(dtoMessage.getSenderId());
		
		MessageEntity messageInfo = new MessageEntity();
		
		messageInfo.setRoom(room);
		messageInfo.setSender(sender);
		messageInfo.setTime(dtoMessage.getTime());
		messageInfo.setContent(dtoMessage.getContent());
		
		MessageEntity savedMessage = messageRepository.save(messageInfo);
		
		DtoMessage topicMessage = new DtoMessage();
		
		topicMessage.setSenderId(savedMessage.getSender().getUserId());
		
		topicMessage.setTime(savedMessage.getTime());
		
		topicMessage.setContent(savedMessage.getContent());
		
		messagingTemplate.convertAndSend("/topic/chat/" + savedMessage.getRoom().getRoomId() , topicMessage);
	    
	}

    
    @Transactional
	@Override
	public void addUserRoom(Integer roomId, DtoMessage dtoMessage) {
		RoomEntity dbRoom = roomRepository.findRoomForUpdate(roomId);
		
		UserEntity user = userRepository.getReferenceById(dtoMessage.getSenderId());
		
		if(dbRoom.getUser1() == null) {
			dbRoom.setUser1(user);
		}else if (dbRoom.getUser2() == null) {
			dbRoom.setUser2(user);
		}else {
			//burası harbi sıkıntı, yönetilmesi gerek,
			System.out.println("Ilgili Room zaten dolu");
		}
		
		roomRepository.save(dbRoom);
		
		//messagingTemplate.convertAndSend("/topic/chat/"+roomId, dtoMessage.getContent());
		
	}

    
    @Transactional
	@Override
	public void leaveUserRoom(Integer roomId, DtoMessage dtoMessage) {
    	
    	Integer userId = dtoMessage.getSenderId();
    	
		RoomEntity userRoom = roomRepository.getReferenceById(roomId);
		
		if(userRoom.getUser1().getUserId() == userId) {
			userRoom.setUser1(null);
		}else if(userRoom.getUser2().getUserId() == userId) {
			userRoom.setUser2(null);
		}else {
			//yönetilmesi gerek gene sıkıntılı bi nokta
			System.out.println("Hatalı bi talepte bulundunuz.");
		}
		
		userRoom = roomRepository.save(userRoom);
		
		//messagingTemplate.convertAndSend("/topic/chat/"+roomId, dtoMessage.getContent());
	}
    
    

}
