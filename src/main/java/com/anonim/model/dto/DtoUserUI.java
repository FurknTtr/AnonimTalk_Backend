package com.anonim.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DtoUserUI {
	
	private Integer userId;
	
	private String userName;
	
	private String mail;
}
