package com.anonim.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoMessage {
	
	
	private Integer senderId;
	
	private String content;
	
	private MessageType type;
	
	private LocalDateTime time;

	
}
