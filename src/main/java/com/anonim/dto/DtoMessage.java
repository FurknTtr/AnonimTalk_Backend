package com.anonim.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoMessage {
	
	private Integer senderId;
	
	private Integer roomId;
	
	private LocalDateTime time;
	
	private String content;
	
}
