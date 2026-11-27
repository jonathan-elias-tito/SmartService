package com.SmartService.SmartService_api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SmartService_api.Entities.Message;

import jakarta.persistence.Id;

public interface MessageRepository extends JpaRepository<Message, Long>{
	


	
}
