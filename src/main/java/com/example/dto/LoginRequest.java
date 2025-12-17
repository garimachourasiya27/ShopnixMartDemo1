package com.example.dto;

import lombok.Data;

@Data
public class LoginRequest {
 //Step 1 for register
//    private String email;
//    private String password;

	//step 2 with JWt
 private String email;
  private String password;
}
