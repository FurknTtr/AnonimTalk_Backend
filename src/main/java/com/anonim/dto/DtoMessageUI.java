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
	
    private Integer roomId;
    
    private Integer senderId;
    
    private String senderNickName;
    
    private LocalDateTime timestamp;
    
    private String content;
    
}
