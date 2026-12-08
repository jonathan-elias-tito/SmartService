	package com.SmartService.SmartService_api.Repository;
	
	import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SmartService_api.Entities.Message;
import com.SmartService_api.Entities.MessageStatus;
	
	public interface MessageRepository extends JpaRepository<Message, Long>{

		List<Message> findByStatusMessage(MessageStatus statusMessage);
		
		
	}
