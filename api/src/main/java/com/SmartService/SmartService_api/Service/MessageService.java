package com.SmartService.SmartService_api.Service;

import org.springframework.stereotype.Service;

import com.SmartService.SmartService_api.Repository.MessageRepository;
import com.SmartService_api.Entities.Message;
import com.SmartService_api.Entities.MessageStatus;




@Service
public class MessageService {
	MessageRepository messageRepository;
	public MessageService(MessageRepository messageRepository) {
this.messageRepository=messageRepository;}

	public  Message saveMessage(Message message) {
	try {	if(message == null) {
			Message realMessage = message;
			realMessage.setStatusMessage(MessageStatus.NAOLIDA_IA);
			realMessage.setRetryCount(0);
		}
		return messageRepository.save(message);
	}catch(IllegalArgumentException e) {throw new IllegalArgumentException(e.getMessage());} 
	}
	public Message fakeIA(Message message) {
		try {
			if(message.getMessage()=="RH") {
				message.setSectorMessageSector(null);;
			}
		}
	}}
