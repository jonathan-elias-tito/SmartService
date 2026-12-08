package com.SmartService.SmartService_api;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Assertions;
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
class MessageServiceTest {

	@Mock
	MessageRepository messageRepository;

	@InjectMocks
	MessageService messageService;

	@Test
	public void DefinitionStatusMessageRH() {
		Message messageRH = new Message(1L, "ferias", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 1,
				"Nao definido");
		when(messageRepository.save(messageRH)).thenReturn(messageRH);
		Message resultRH = messageService.fakeIA(messageRH);
		Assertions.assertEquals(MessageSector.RH, resultRH.getSectorMessageSector());
		Assertions.assertEquals(MessageStatus.DEFINIDA, resultRH.getStatusMessage());
		verify(messageRepository).save(resultRH);

	}

	@Test
	public void DefinitionofStatusMessageaJUD() {
		Message messageJUD = new Message(2L, "judicial", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 1,
				"Nao definido");
		when(messageRepository.save(messageJUD)).thenReturn(messageJUD);
		Message resultJUD = messageService.fakeIA(messageJUD);
		Assertions.assertEquals(MessageSector.JUDICIAL, resultJUD.getSectorMessageSector());
		Assertions.assertEquals(MessageStatus.DEFINIDA, resultJUD.getStatusMessage());
		verify(messageRepository).save(resultJUD);
	}

	@Test
	public void DefinitionofStatusMessageaFINC() {
		Message messageFINC = new Message(3L, "financeiro", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 1,
				"Nao definido");
		when(messageRepository.save(messageFINC)).thenReturn(messageFINC);
		Message resultFINC = messageService.fakeIA(messageFINC);
		Assertions.assertEquals(MessageSector.FINCANCEIRO, resultFINC.getSectorMessageSector());
		Assertions.assertEquals(MessageStatus.DEFINIDA, resultFINC.getStatusMessage());
		verify(messageRepository).save(resultFINC);
	}

	@Test
	public void shouldKeepSectorIndefinidoWhenKeywordNotFound() {
		Message message = new Message(4L, "tecnologia", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 1,
				"Nao definido");
		when(messageRepository.save(message)).thenReturn(message);
		message = messageService.fakeIA(message);
		Assertions.assertEquals(MessageSector.INDEFINIDO, message.getSectorMessageSector());
		Assertions.assertEquals(MessageStatus.NAOLIDA_IA, message.getStatusMessage());
		Assertions.assertEquals("Setor nao encontrado", message.getLastError());
		verify(messageRepository).save(message);

	}

	@Test
	public void shouldSetStatusToErrorWhenMaxRetriesExceeded() {
		Message message = new Message(5L, "tecnologia", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 4,
				"Setor nao encontrado");

		when(messageRepository.findByStatusMessage(MessageStatus.NAOLIDA_IA)).thenReturn(List.of(message));

		messageService.retryPendingMessages();
		Assertions.assertEquals("Setor nao encontrado", message.getLastError());
		Assertions.assertEquals(MessageStatus.ERROR, message.getStatusMessage());
		verify(messageRepository).save(message);
	}

	@Test
	public void shouldRetryAndKeepStatusNaoLidaIaWhenWithinRetryLimit() {
		Message message = new Message(6L, "tecnologia", MessageStatus.NAOLIDA_IA, MessageSector.INDEFINIDO, 3,
				"Setor nao encontrado");
		when(messageRepository.findByStatusMessage(MessageStatus.NAOLIDA_IA)).thenReturn(List.of(message));
		messageService.retryPendingMessages();
		Assertions.assertEquals(MessageStatus.NAOLIDA_IA, message.getStatusMessage());
		Assertions.assertEquals(4, message.getRetryCount());
		verify(messageRepository).save(message);
	}
}
