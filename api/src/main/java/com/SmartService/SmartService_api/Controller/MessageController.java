package com.SmartService.SmartService_api.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SmartService.SmartService_api.Service.MessageService;
import com.SmartService_api.Entities.Message;
@RequestMapping("/messages")
@RestController
public class MessageController {
	private MessageService messageService; 
	
	public MessageController (MessageService messageService) {
		this.messageService = messageService;
	}
	@PostMapping
	public  ResponseEntity<Message> post (@RequestBody Message message) {
		return ResponseEntity.ok().body(messageService.saveMessage(message));
	}
	
	@GetMapping("/{id}")
	public  ResponseEntity<Message> get(@PathVariable Long id){
		Message message = messageService.findById(id);
		return ResponseEntity.ok().body(message);	
	}
	@PutMapping("/{id}")
	public ResponseEntity<Message> update(@PathVariable Long id, @RequestBody Message newMessage ){
		Message message =  messageService.findById(id);
		message.setMessage(newMessage.getMessage()) ;
		message = messageService.saveMessage(message);
		return ResponseEntity.ok().body(message);
	}
	
}
