package com.SmartService_api.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Message {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;

	public void setId(Long id) {
		Id = id;
	}

	public void setRetryCount(Integer retryCount) {
		this.retryCount = retryCount;
	}

	private String message;
	@Enumerated(EnumType.STRING)
	private MessageStatus statusMessage;
	@Enumerated(EnumType.STRING)
	private MessageSector sectorMessage;
	private Integer retryCount = 0;
	private String lastError;

	public Message(Long id, String message, MessageStatus statusMessage, MessageSector sectorMessage,
			Integer retryCount, String lastError) {
		super();
		Id = id;
		this.message = message;
		this.statusMessage = statusMessage;
		this.sectorMessage = sectorMessage;
		this.retryCount = retryCount;
		this.lastError = lastError;
	}
	public Message() {}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public MessageStatus getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(MessageStatus statusMessage) {
		this.statusMessage = statusMessage;
	}

	public MessageSector getSectorMessageSector() {
		return sectorMessage;
	}

	public void setSectorMessageSector(MessageSector sectorMessageSector) {
		this.sectorMessage = sectorMessageSector;
	}

	public String getLastError() {
		return lastError;
	}

	public void setLastError(String lastError) {
		this.lastError = lastError;
	}

	public Long getId() {
		return Id;
	}

	public Integer getRetryCount() {
		return retryCount;
	}
}
