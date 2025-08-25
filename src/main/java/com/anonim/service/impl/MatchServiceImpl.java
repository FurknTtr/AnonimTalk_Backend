package com.anonim.service.impl;

import java.util.Queue;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.anonim.dto.DtoUser;
import com.anonim.dto.DtoUserUI;
import com.anonim.entity.RoomEntity;
import com.anonim.entity.UserEntity;
import com.anonim.repository.RoomRepository;
import com.anonim.repository.UserRepository;
import com.anonim.service.IChatService;
import com.anonim.service.IMatchService;

import jakarta.transaction.Transactional;


@Service
public class MatchServiceImpl implements IMatchService{
	
	@Autowired
	private Queue<DtoUserUI> userMatchList;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RoomRepository roomRepository;
	
	@Autowired
	private IChatService chatService;

	
	@Override
	@Transactional
	public DtoUserUI UserRegisterAndAddQueue(DtoUser user) {
		
		UserEntity userEntity = new UserEntity();
		DtoUserUI dtoUserUI = new DtoUserUI();
		BeanUtils.copyProperties(user, userEntity);
		UserEntity dbUserEntity = userRepository.save(userEntity);
		BeanUtils.copyProperties(dbUserEntity, dtoUserUI);
		userMatchList.add(dtoUserUI);
		
		return dtoUserUI;
		
	}
	
	
	@Scheduled(fixedRate = 5000)
	@Transactional
	public void proccessMatchMakingQueue() {
		
		while(userMatchList.size() >= 2) {
			DtoUserUI userUI1 = userMatchList.remove(); 
			DtoUserUI userUI2 = userMatchList.remove();
			
			UserEntity user1 = userRepository.getReferenceById(userUI1.getUserId());
			UserEntity user2 = userRepository.getReferenceById(userUI2.getUserId());
			
			RoomEntity room = new RoomEntity(null, user1, user2);
			roomRepository.save(room);
			
			
			chatService.notifyMatchFound(userUI1.getUserId(), userUI2.getUserId(), room.getRoomId());
            
		}
	}

	

	@Override
	public void leaveQueue(Integer id) {
		
		UserEntity dbUser = userRepository.getReferenceById(id);
		DtoUserUI rmvUser = new DtoUserUI();
		BeanUtils.copyProperties(dbUser, rmvUser);
		userMatchList.remove(rmvUser);
		userRepository.deleteById(id);
		
	}
	
}
