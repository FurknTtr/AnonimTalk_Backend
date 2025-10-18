package com.anonim.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DtoMessageUI {
	
	private Integer messageId;
	
    private Integer senderId;
	
    private Integer roomId;
    
    private String senderNickName;
    
    private LocalDateTime timestamp;
    
    private String content;
    
}
