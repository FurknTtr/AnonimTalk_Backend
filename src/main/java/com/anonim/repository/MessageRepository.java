package com.anonim.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anonim.entity.MessageEntity;

public interface MessageRepository extends JpaRepository<MessageEntity, Integer> {

	
}
