package com.food.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AITestController {
	
	private final ChatModel chatModel;

	@GetMapping("/test")
	public ResponseEntity<String> testAI(
			@RequestParam(defaultValue = "Explain SpringAI in one Sentence") String message){
		
		String response = ChatClient.create(chatModel)
				.prompt()
				.user(message)
				.call()
				.content();
		
		return ResponseEntity.ok(response);
				
	}
		
}
