package com.SmartService.SmartService_api;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.SmartService.SmartService_api.Repository.MessageRepository;
import com.SmartService.SmartService_api.Service.MessageService;
import com.SmartService_api.Entities.Message;
import com.SmartService_api.Entities.MessageSector;
import com.SmartService_api.Entities.MessageStatus;

@ExtendWith(MockitoExtension.class)
class MessageServiceTests {

	@Mock
	MessageRepository messageRepository;

	@InjectMocks
	MessageService messageService;

	@Test


	public void testeDeMensagem() {
		Message messageTest = new Message(1L, "ferias", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 1,
				"Nao definido");
		when(messageRepository.save(messageTest)).thenReturn(messageTest);

		Message result = messageService.fakeIA(messageTest);
	}

}
