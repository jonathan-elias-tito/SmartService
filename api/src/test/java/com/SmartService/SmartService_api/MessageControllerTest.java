package com.SmartService.SmartService_api;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.SmartService.SmartService_api.Controller.MessageController;
import com.SmartService.SmartService_api.Service.MessageService;
import com.SmartService_api.Entities.Message;
import com.SmartService_api.Entities.MessageSector;
import com.SmartService_api.Entities.MessageStatus;
@ExtendWith(MockitoExtension.class)
public class MessageControllerTest {
	
	@Mock
MessageService messageService;
@InjectMocks
MessageController messageController;
	
	@Test
	public void testpost () {
		Message message= new Message(1L, "Teste", MessageStatus.NAOLIDA_IA, MessageSector.RH,2 , "NULO");
		when(messageService.saveMessage(message)).thenReturn(message);
	 ResponseEntity<Message> response = messageController.post(message);
	 message = response.getBody();
		Assertions.assertEquals(MessageStatus.NAOLIDA_IA, message.getStatusMessage());
		verify(messageService).saveMessage(message);
}
	@Test
public void testget() {
		Message message = new Message(2L, "Teste", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 1, "NULO");
		when(messageService.findById(message.getId())).thenReturn(message);
		 ResponseEntity<Message> messageID = messageController.get(message.getId());
		Message response = messageID.getBody();
		 Assertions.assertEquals(2, response.getId());
		verify(messageService).findById(response.getId());
		System.out.println(messageID.getStatusCode());
	}
	@Test
	public void testErrorGet() {
	    Long id = 9L;
	    when(messageService.findById(id)).thenThrow(new IllegalArgumentException("Mensagem não encontrada"));

	    Assertions.assertThrows(IllegalArgumentException.class, () -> messageController.get(id));

	    verify(messageService).findById(id);
	}
}