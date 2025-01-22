package com.example.Timesheet.Exception;

import java.security.KeyStore.PrivateKeyEntry;
import java.time.LocalDateTime;

public class ErrorRespond {
	private LocalDateTime timestamp;
	private String messageString;
	private String detailString;

     public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getMessageString() {
		return messageString;
	}

	public void setMessageString(String messageString) {
		this.messageString = messageString;
	}

	public String getDetailString() {
		return detailString;
	}

	public void setDetailString(String detailString) {
		this.detailString = detailString;
	}

	public ErrorRespond(LocalDateTime timestamp,String messageString,String details) {
		this.timestamp=timestamp;
		this.messageString=messageString;
		this.detailString=details;
	}
     
}
