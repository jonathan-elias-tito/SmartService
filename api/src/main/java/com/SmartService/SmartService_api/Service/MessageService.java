package com.SmartService.SmartService_api.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.SmartService.SmartService_api.Repository.MessageRepository;
import com.SmartService.SmartService_api.SmartServiceApiApplication;
import com.SmartService_api.Entities.Message;
import com.SmartService_api.Entities.MessageSector;
import com.SmartService_api.Entities.MessageStatus;

@Service
@EnableScheduling
public class MessageService {

	private final MessageRepository messageRepository;

	public MessageService(MessageRepository messageRepository) {
		this.messageRepository = messageRepository;
	}

	public Message saveMessage(Message message) {
		if (message == null) {
			throw new IllegalArgumentException("Erro");
		}
		message.setStatusMessage(MessageStatus.NAOLIDA_IA);
		message.setRetryCount(0);

		messageRepository.save(message);
		return fakeIA(message);
	}

	public Message fakeIA(Message message) {
		try {
			if (message.getMessage().equalsIgnoreCase("ferias")) {
				message.setSectorMessageSector(MessageSector.RH);
				message.setStatusMessage(MessageStatus.DEFINIDA);

			} else if (message.getMessage().equalsIgnoreCase("financeiro")) {
				message.setSectorMessageSector(MessageSector.FINCANCEIRO);
				message.setStatusMessage(MessageStatus.DEFINIDA);
			} else if (message.getMessage().equalsIgnoreCase("judicial")) {
				message.setSectorMessageSector(MessageSector.JUDICIAL);
				message.setStatusMessage(MessageStatus.DEFINIDA);
			}

			else {
				message.setRetryCount(message.getRetryCount() + 1);
				message.setStatusMessage(MessageStatus.NAOLIDA_IA);
				message.setSectorMessageSector(MessageSector.INDEFINIDO);
				message.setLastError("Setor nao encontrado");
			}
		} catch (Exception e) {
			message.setRetryCount(message.getRetryCount() + 1);
			message.setStatusMessage(MessageStatus.NAOLIDA_IA);
			message.setSectorMessageSector(MessageSector.INDEFINIDO);
			message.setLastError(e.getMessage());
		}
		return messageRepository.save(message);
	}

	public List<Message> findByStatusMessage(MessageStatus statusMessage) {
		if (statusMessage == null) {
			throw new IllegalArgumentException("status not found");
		}
		List<Message> list = messageRepository.findByStatusMessage(statusMessage);

		return list;
	}

	public Message findById(Long id) {
		if (id == null || id < 0) {
			throw new IllegalArgumentException("Id not found");
		}
		Optional<Message> optionalMessageId = messageRepository.findById(id);
		if (optionalMessageId.isEmpty()) {
			throw new IllegalArgumentException("Id not found");
		}
		Message messageId = optionalMessageId.get();
		return messageId;
	}

	public Message routeManually(Long id) {
		Message message = findById(id);
		if (message.getStatusMessage() == MessageStatus.NAOLIDA_IA) {
			message.setStatusMessage(MessageStatus.LIDA_MANUALMENTE);
		} else {
			throw new IllegalStateException("not routelly manualy");
		}

		return messageRepository.save(message);
	}

	@Scheduled(fixedDelay = 30000)
	public void retryPendingMessages() {
		List<Message> list = findByStatusMessage(MessageStatus.NAOLIDA_IA);
		for (Message obj : list) {
			if ( obj.getRetryCount() <= 3 ) {
				try {
					fakeIA(obj);
					messageRepository.save(obj);
				} catch (Exception e) {
					obj.setStatusMessage(MessageStatus.NAOLIDA_IA);
					messageRepository.save(obj);
				}
			} else {
				System.out.println("Timeout");
				obj.setStatusMessage(MessageStatus.ERROR);
				messageRepository.save(obj);

			}
		}
	}

}
